.class public final LX8/m0;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final synthetic k:I


# instance fields
.field public final a:Le/i;

.field public final b:I

.field public final c:I

.field public final d:I

.field public final e:I

.field public final f:Lq8/W2;

.field public final g:Lcom/apple/android/music/room/h;

.field public final h:I

.field public final i:I

.field public final j:I


# direct methods
.method public constructor <init>(Le/i;)V
    .locals 2

    .line 1
    const-string v0, "mCtx"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LX8/m0;->a:Le/i;

    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const v1, 0x7f0b001e

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getInteger(I)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    iput v0, p0, LX8/m0;->b:I

    .line 23
    .line 24
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    const v1, 0x7f0b001f

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getInteger(I)I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    iput v0, p0, LX8/m0;->c:I

    .line 36
    .line 37
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    const v1, 0x7f0b0021

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getInteger(I)I

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    iput v0, p0, LX8/m0;->d:I

    .line 49
    .line 50
    const/4 v0, 0x2

    .line 51
    iput v0, p0, LX8/m0;->e:I

    .line 52
    .line 53
    new-instance v0, Lq8/W2;

    .line 54
    .line 55
    invoke-direct {v0}, Lq8/W2;-><init>()V

    .line 56
    .line 57
    .line 58
    iput-object v0, p0, LX8/m0;->f:Lq8/W2;

    .line 59
    .line 60
    new-instance v0, Lcom/apple/android/music/room/h;

    .line 61
    .line 62
    invoke-direct {v0}, Lcom/apple/android/music/room/h;-><init>()V

    .line 63
    .line 64
    .line 65
    iput-object v0, p0, LX8/m0;->g:Lcom/apple/android/music/room/h;

    .line 66
    .line 67
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    const v1, 0x7f07013a

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    iput v0, p0, LX8/m0;->h:I

    .line 79
    .line 80
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    const v1, 0x7f07012d

    .line 85
    .line 86
    .line 87
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    iput v0, p0, LX8/m0;->i:I

    .line 92
    .line 93
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    const v0, 0x7f07012e

    .line 98
    .line 99
    .line 100
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 101
    .line 102
    .line 103
    move-result p1

    .line 104
    iput p1, p0, LX8/m0;->j:I

    .line 105
    .line 106
    return-void
.end method

.method public static synthetic c(LX8/m0;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/room/MultiRoomEpoxyController;ILjava/lang/String;I)V
    .locals 6

    .line 1
    and-int/lit8 p5, p5, 0x8

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    const/4 p4, 0x0

    .line 6
    :cond_0
    move-object v4, p4

    .line 7
    const/4 v5, 0x0

    .line 8
    move-object v0, p0

    .line 9
    move-object v1, p1

    .line 10
    move-object v2, p2

    .line 11
    move v3, p3

    .line 12
    invoke-virtual/range {v0 .. v5}, LX8/m0;->b(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/room/MultiRoomEpoxyController;ILjava/lang/String;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public static h(LX8/m0;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/room/MultiRoomEpoxyController;I)V
    .locals 3

    .line 1
    and-int/lit8 p3, p3, 0x8

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    const/4 p3, 0x0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 p3, 0x1

    .line 8
    :goto_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const/4 v1, 0x0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDescription()Lcom/apple/android/music/mediaapi/models/internals/Description;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Description;->getStandard()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    move-object v0, v1

    .line 30
    :goto_1
    if-eqz p3, :cond_3

    .line 31
    .line 32
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 33
    .line 34
    .line 35
    move-result-object p3

    .line 36
    if-eqz p3, :cond_2

    .line 37
    .line 38
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDescription()Lcom/apple/android/music/mediaapi/models/internals/Description;

    .line 39
    .line 40
    .line 41
    move-result-object p3

    .line 42
    if-eqz p3, :cond_2

    .line 43
    .line 44
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/internals/Description;->getStandard()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p3

    .line 48
    move-object v0, v1

    .line 49
    move-object v1, p3

    .line 50
    goto :goto_2

    .line 51
    :cond_2
    move-object v0, v1

    .line 52
    :cond_3
    :goto_2
    if-eqz v0, :cond_4

    .line 53
    .line 54
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 55
    .line 56
    .line 57
    move-result p3

    .line 58
    if-nez p3, :cond_5

    .line 59
    .line 60
    :cond_4
    if-eqz v1, :cond_6

    .line 61
    .line 62
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 63
    .line 64
    .line 65
    move-result p3

    .line 66
    if-nez p3, :cond_5

    .line 67
    .line 68
    goto :goto_3

    .line 69
    :cond_5
    new-instance p3, Lcom/apple/android/music/K0;

    .line 70
    .line 71
    invoke-direct {p3}, Lcom/apple/android/music/K0;-><init>()V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    invoke-virtual {p3, v2}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p3}, Lcom/airbnb/epoxy/w;->t()V

    .line 82
    .line 83
    .line 84
    iput-object v0, p3, Lcom/apple/android/music/K0;->l:Ljava/lang/String;

    .line 85
    .line 86
    invoke-virtual {p3}, Lcom/airbnb/epoxy/w;->t()V

    .line 87
    .line 88
    .line 89
    iput-object v1, p3, Lcom/apple/android/music/K0;->x:Ljava/lang/String;

    .line 90
    .line 91
    invoke-virtual {p3}, Lcom/airbnb/epoxy/w;->t()V

    .line 92
    .line 93
    .line 94
    new-instance v0, LG4/A;

    .line 95
    .line 96
    invoke-direct {v0, p0, p1}, LG4/A;-><init>(LX8/m0;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {p3}, Lcom/airbnb/epoxy/w;->t()V

    .line 100
    .line 101
    .line 102
    iput-object v0, p3, Lcom/apple/android/music/K0;->k:LG4/A;

    .line 103
    .line 104
    invoke-interface {p2, p3}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 105
    .line 106
    .line 107
    :cond_6
    :goto_3
    return-void
.end method

.method public static l(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/common/t0;
    .locals 2

    .line 1
    const-string v0, "ctx"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/apple/android/music/common/t0;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/common/t0;-><init>(Landroid/content/Context;Lp7/a;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, v0, Lcom/apple/android/music/common/t0;->W:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 13
    .line 14
    return-object v0
.end method


# virtual methods
.method public final a(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/room/MultiRoomEpoxyController;ILjava/lang/String;Ljava/lang/String;)V
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move/from16 v3, p3

    .line 8
    .line 9
    move-object/from16 v4, p4

    .line 10
    .line 11
    instance-of v5, v1, Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 12
    .line 13
    if-nez v5, :cond_0

    .line 14
    .line 15
    goto/16 :goto_9

    .line 16
    .line 17
    :cond_0
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 18
    .line 19
    .line 20
    move-result-object v5

    .line 21
    if-eqz v5, :cond_1

    .line 22
    .line 23
    const-string v7, "contents"

    .line 24
    .line 25
    invoke-interface {v5, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v5

    .line 29
    check-cast v5, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 30
    .line 31
    if-eqz v5, :cond_1

    .line 32
    .line 33
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 34
    .line 35
    .line 36
    move-result-object v5

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    const/4 v5, 0x0

    .line 39
    :goto_0
    if-eqz v5, :cond_2

    .line 40
    .line 41
    invoke-static {v5}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v7

    .line 45
    check-cast v7, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 46
    .line 47
    if-eqz v7, :cond_2

    .line 48
    .line 49
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 50
    .line 51
    .line 52
    move-result v7

    .line 53
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 54
    .line 55
    .line 56
    move-result-object v7

    .line 57
    goto :goto_1

    .line 58
    :cond_2
    const/4 v7, 0x0

    .line 59
    :goto_1
    iget-object v8, v0, LX8/m0;->a:Le/i;

    .line 60
    .line 61
    const v9, 0x7f0b001e

    .line 62
    .line 63
    .line 64
    const-string v10, "Grid+ShortCopy"

    .line 65
    .line 66
    const-string v11, "Grid"

    .line 67
    .line 68
    iget v12, v0, LX8/m0;->c:I

    .line 69
    .line 70
    if-nez v7, :cond_3

    .line 71
    .line 72
    goto :goto_2

    .line 73
    :cond_3
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 74
    .line 75
    .line 76
    move-result v13

    .line 77
    const/16 v14, 0xe

    .line 78
    .line 79
    if-ne v13, v14, :cond_5

    .line 80
    .line 81
    invoke-static {v4, v11}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v11

    .line 85
    if-nez v11, :cond_4

    .line 86
    .line 87
    invoke-static {v4, v10}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result v10

    .line 91
    if-eqz v10, :cond_12

    .line 92
    .line 93
    :cond_4
    invoke-virtual {v8}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 94
    .line 95
    .line 96
    move-result-object v10

    .line 97
    invoke-virtual {v10, v9}, Landroid/content/res/Resources;->getInteger(I)I

    .line 98
    .line 99
    .line 100
    move-result v12

    .line 101
    goto/16 :goto_6

    .line 102
    .line 103
    :cond_5
    :goto_2
    const v13, -0x4086da1f

    .line 104
    .line 105
    .line 106
    const-string v14, "SmallStack"

    .line 107
    .line 108
    if-nez v7, :cond_6

    .line 109
    .line 110
    goto :goto_3

    .line 111
    :cond_6
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 112
    .line 113
    .line 114
    move-result v15

    .line 115
    const/4 v6, 0x2

    .line 116
    if-ne v15, v6, :cond_b

    .line 117
    .line 118
    if-eqz v4, :cond_12

    .line 119
    .line 120
    invoke-virtual {v4}, Ljava/lang/String;->hashCode()I

    .line 121
    .line 122
    .line 123
    move-result v6

    .line 124
    if-eq v6, v13, :cond_9

    .line 125
    .line 126
    const v13, 0x21ff66

    .line 127
    .line 128
    .line 129
    if-eq v6, v13, :cond_8

    .line 130
    .line 131
    const v11, 0x32eda20c

    .line 132
    .line 133
    .line 134
    if-eq v6, v11, :cond_7

    .line 135
    .line 136
    goto/16 :goto_6

    .line 137
    .line 138
    :cond_7
    invoke-virtual {v4, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    move-result v6

    .line 142
    if-nez v6, :cond_a

    .line 143
    .line 144
    goto/16 :goto_6

    .line 145
    .line 146
    :cond_8
    invoke-virtual {v4, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 147
    .line 148
    .line 149
    move-result v6

    .line 150
    if-nez v6, :cond_a

    .line 151
    .line 152
    goto :goto_6

    .line 153
    :cond_9
    invoke-virtual {v4, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 154
    .line 155
    .line 156
    move-result v6

    .line 157
    if-eqz v6, :cond_12

    .line 158
    .line 159
    :cond_a
    invoke-virtual {v8}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 160
    .line 161
    .line 162
    move-result-object v6

    .line 163
    invoke-virtual {v6, v9}, Landroid/content/res/Resources;->getInteger(I)I

    .line 164
    .line 165
    .line 166
    move-result v12

    .line 167
    goto :goto_6

    .line 168
    :cond_b
    :goto_3
    if-nez v7, :cond_c

    .line 169
    .line 170
    goto :goto_4

    .line 171
    :cond_c
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 172
    .line 173
    .line 174
    move-result v6

    .line 175
    const/16 v9, 0x9

    .line 176
    .line 177
    if-ne v6, v9, :cond_d

    .line 178
    .line 179
    if-eqz v4, :cond_12

    .line 180
    .line 181
    invoke-virtual {v4, v14}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 182
    .line 183
    .line 184
    move-result v6

    .line 185
    if-nez v6, :cond_12

    .line 186
    .line 187
    const-string v6, "Default+Copy"

    .line 188
    .line 189
    invoke-virtual {v4, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 190
    .line 191
    .line 192
    goto :goto_6

    .line 193
    :cond_d
    :goto_4
    if-eqz v4, :cond_12

    .line 194
    .line 195
    invoke-virtual {v4}, Ljava/lang/String;->hashCode()I

    .line 196
    .line 197
    .line 198
    move-result v6

    .line 199
    if-eq v6, v13, :cond_10

    .line 200
    .line 201
    const v9, -0x4419a6

    .line 202
    .line 203
    .line 204
    if-eq v6, v9, :cond_f

    .line 205
    .line 206
    const v9, 0x409cad34

    .line 207
    .line 208
    .line 209
    if-eq v6, v9, :cond_e

    .line 210
    .line 211
    goto :goto_6

    .line 212
    :cond_e
    const-string v6, "Spotlight"

    .line 213
    .line 214
    invoke-virtual {v4, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 215
    .line 216
    .line 217
    move-result v6

    .line 218
    if-eqz v6, :cond_12

    .line 219
    .line 220
    goto :goto_5

    .line 221
    :cond_f
    const-string v6, "Spotlight+ShortCopy"

    .line 222
    .line 223
    invoke-virtual {v4, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 224
    .line 225
    .line 226
    move-result v6

    .line 227
    if-nez v6, :cond_11

    .line 228
    .line 229
    goto :goto_6

    .line 230
    :cond_10
    invoke-virtual {v4, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 231
    .line 232
    .line 233
    move-result v6

    .line 234
    if-nez v6, :cond_11

    .line 235
    .line 236
    goto :goto_6

    .line 237
    :cond_11
    :goto_5
    invoke-virtual {v8}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 238
    .line 239
    .line 240
    move-result-object v6

    .line 241
    const v9, 0x7f0b0016

    .line 242
    .line 243
    .line 244
    invoke-virtual {v6, v9}, Landroid/content/res/Resources;->getInteger(I)I

    .line 245
    .line 246
    .line 247
    move-result v12

    .line 248
    :cond_12
    :goto_6
    invoke-static {v8, v1}, LX8/m0;->l(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/common/t0;

    .line 249
    .line 250
    .line 251
    move-result-object v6

    .line 252
    move-object v9, v1

    .line 253
    check-cast v9, Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 254
    .line 255
    invoke-virtual {v0, v9, v6, v12, v2}, LX8/m0;->d(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/common/t0;ILcom/airbnb/epoxy/r;)V

    .line 256
    .line 257
    .line 258
    if-eqz v5, :cond_16

    .line 259
    .line 260
    new-instance v9, Lc8/a;

    .line 261
    .line 262
    invoke-direct {v9}, Lc8/a;-><init>()V

    .line 263
    .line 264
    .line 265
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 266
    .line 267
    .line 268
    move-result-object v10

    .line 269
    new-instance v11, Ljava/lang/StringBuilder;

    .line 270
    .line 271
    const-string v13, "element:"

    .line 272
    .line 273
    invoke-direct {v11, v13}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 274
    .line 275
    .line 276
    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 277
    .line 278
    .line 279
    const-string v10, ":carousel"

    .line 280
    .line 281
    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 282
    .line 283
    .line 284
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 285
    .line 286
    .line 287
    move-result-object v10

    .line 288
    invoke-virtual {v9, v10}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 289
    .line 290
    .line 291
    int-to-float v10, v12

    .line 292
    invoke-virtual {v9, v10}, Lc8/a;->G(F)Lc8/a;

    .line 293
    .line 294
    .line 295
    iget v10, v0, LX8/m0;->j:I

    .line 296
    .line 297
    invoke-virtual {v9, v10}, Lc8/a;->L(I)Lc8/a;

    .line 298
    .line 299
    .line 300
    new-instance v16, Lcom/airbnb/epoxy/Carousel$b;

    .line 301
    .line 302
    invoke-virtual {v8}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 303
    .line 304
    .line 305
    move-result-object v10

    .line 306
    const v11, 0x7f0705cc

    .line 307
    .line 308
    .line 309
    invoke-virtual {v10, v11}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 310
    .line 311
    .line 312
    move-result v18

    .line 313
    invoke-virtual {v8}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 314
    .line 315
    .line 316
    move-result-object v10

    .line 317
    const v11, 0x7f070130

    .line 318
    .line 319
    .line 320
    invoke-virtual {v10, v11}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 321
    .line 322
    .line 323
    move-result v20

    .line 324
    iget v10, v0, LX8/m0;->i:I

    .line 325
    .line 326
    iget v11, v0, LX8/m0;->h:I

    .line 327
    .line 328
    move/from16 v19, v11

    .line 329
    .line 330
    move/from16 v21, v10

    .line 331
    .line 332
    move/from16 v17, v11

    .line 333
    .line 334
    invoke-direct/range {v16 .. v21}, Lcom/airbnb/epoxy/Carousel$b;-><init>(IIIII)V

    .line 335
    .line 336
    .line 337
    move-object/from16 v10, v16

    .line 338
    .line 339
    invoke-virtual {v9, v10}, Lc8/a;->K(Lcom/airbnb/epoxy/Carousel$b;)V

    .line 340
    .line 341
    .line 342
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 343
    .line 344
    .line 345
    move-result-object v10

    .line 346
    invoke-virtual {v9, v10}, Lc8/a;->E(Ljava/lang/String;)Lc8/a;

    .line 347
    .line 348
    .line 349
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 350
    .line 351
    .line 352
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 353
    .line 354
    .line 355
    new-instance v10, LX8/O;

    .line 356
    .line 357
    invoke-direct {v10, v0, v1, v3}, LX8/O;-><init>(LX8/m0;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 358
    .line 359
    .line 360
    invoke-virtual {v9, v10}, Lc8/a;->H(Lcom/airbnb/epoxy/b0;)Lc8/a;

    .line 361
    .line 362
    .line 363
    new-instance v10, LX8/P;

    .line 364
    .line 365
    invoke-direct {v10, v0, v1, v3}, LX8/P;-><init>(LX8/m0;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 366
    .line 367
    .line 368
    invoke-virtual {v9, v10}, Lc8/a;->J(Lcom/airbnb/epoxy/i0;)Lc8/a;

    .line 369
    .line 370
    .line 371
    new-instance v3, Ljava/util/ArrayList;

    .line 372
    .line 373
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 374
    .line 375
    .line 376
    array-length v10, v5

    .line 377
    const/4 v11, 0x0

    .line 378
    :goto_7
    if-ge v11, v10, :cond_15

    .line 379
    .line 380
    aget-object v12, v5, v11

    .line 381
    .line 382
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 383
    .line 384
    .line 385
    move-result-object v14

    .line 386
    if-eqz v14, :cond_13

    .line 387
    .line 388
    invoke-static {v12, v8, v7, v4}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->e(Lcom/apple/android/music/mediaapi/models/MediaEntity;Le/i;Ljava/lang/Integer;Ljava/lang/String;)F

    .line 389
    .line 390
    .line 391
    move-result v14

    .line 392
    invoke-static {v12, v4}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)Ljava/lang/String;

    .line 393
    .line 394
    .line 395
    move-result-object v15

    .line 396
    invoke-static {v12, v8, v7, v4}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->f(Lcom/apple/android/music/mediaapi/models/MediaEntity;Le/i;Ljava/lang/Integer;Ljava/lang/String;)Ljava/lang/String;

    .line 397
    .line 398
    .line 399
    move-result-object v1

    .line 400
    new-instance v4, Lcom/apple/android/music/u1;

    .line 401
    .line 402
    invoke-direct {v4}, Lcom/apple/android/music/u1;-><init>()V

    .line 403
    .line 404
    .line 405
    move-object/from16 v16, v5

    .line 406
    .line 407
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 408
    .line 409
    .line 410
    move-result-object v5

    .line 411
    move-object/from16 v17, v7

    .line 412
    .line 413
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 414
    .line 415
    .line 416
    move-result-object v7

    .line 417
    move-object/from16 v18, v8

    .line 418
    .line 419
    new-instance v8, Ljava/lang/StringBuilder;

    .line 420
    .line 421
    invoke-direct {v8, v13}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 422
    .line 423
    .line 424
    invoke-virtual {v8, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 425
    .line 426
    .line 427
    const-string v5, ":relationship:"

    .line 428
    .line 429
    invoke-virtual {v8, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 430
    .line 431
    .line 432
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 433
    .line 434
    .line 435
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 436
    .line 437
    .line 438
    move-result-object v5

    .line 439
    invoke-virtual {v4, v5}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 440
    .line 441
    .line 442
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 443
    .line 444
    .line 445
    move-result-object v5

    .line 446
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 447
    .line 448
    .line 449
    iput-object v5, v4, Lcom/apple/android/music/u1;->U:Ljava/lang/String;

    .line 450
    .line 451
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 452
    .line 453
    .line 454
    move-result v5

    .line 455
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 456
    .line 457
    .line 458
    iput v5, v4, Lcom/apple/android/music/u1;->V:I

    .line 459
    .line 460
    invoke-static {v12}, Lcom/apple/android/music/i0;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/i0;

    .line 461
    .line 462
    .line 463
    move-result-object v5

    .line 464
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 465
    .line 466
    .line 467
    iput-object v5, v4, Lcom/apple/android/music/u1;->W:Lcom/apple/android/music/i0;

    .line 468
    .line 469
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 470
    .line 471
    .line 472
    move-result-object v5

    .line 473
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 474
    .line 475
    .line 476
    iput-object v5, v4, Lcom/apple/android/music/u1;->Q:Ljava/lang/String;

    .line 477
    .line 478
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 479
    .line 480
    .line 481
    iput v14, v4, Lcom/apple/android/music/u1;->T:F

    .line 482
    .line 483
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 484
    .line 485
    .line 486
    move-result-object v5

    .line 487
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 488
    .line 489
    .line 490
    iput-object v5, v4, Lcom/apple/android/music/u1;->x:Ljava/lang/String;

    .line 491
    .line 492
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 493
    .line 494
    .line 495
    iput-object v1, v4, Lcom/apple/android/music/u1;->y:Ljava/lang/String;

    .line 496
    .line 497
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 498
    .line 499
    .line 500
    iput-object v15, v4, Lcom/apple/android/music/u1;->H:Ljava/lang/String;

    .line 501
    .line 502
    invoke-static {v12}, Lcom/apple/android/music/i0;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/i0;

    .line 503
    .line 504
    .line 505
    move-result-object v1

    .line 506
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 507
    .line 508
    .line 509
    iput-object v1, v4, Lcom/apple/android/music/u1;->W:Lcom/apple/android/music/i0;

    .line 510
    .line 511
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 512
    .line 513
    .line 514
    move-result v1

    .line 515
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 516
    .line 517
    .line 518
    iput-boolean v1, v4, Lcom/apple/android/music/u1;->L:Z

    .line 519
    .line 520
    invoke-static {v12}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->g(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 521
    .line 522
    .line 523
    move-result v1

    .line 524
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 525
    .line 526
    .line 527
    iput-boolean v1, v4, Lcom/apple/android/music/u1;->M:Z

    .line 528
    .line 529
    new-instance v1, LX8/T;

    .line 530
    .line 531
    move-object/from16 v5, p5

    .line 532
    .line 533
    invoke-direct {v1, v12, v0, v6, v5}, LX8/T;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;LX8/m0;Lcom/apple/android/music/common/t0;Ljava/lang/String;)V

    .line 534
    .line 535
    .line 536
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 537
    .line 538
    .line 539
    iput-object v1, v4, Lcom/apple/android/music/u1;->k:LX8/T;

    .line 540
    .line 541
    new-instance v1, LX8/U;

    .line 542
    .line 543
    invoke-direct {v1, v0, v12}, LX8/U;-><init>(LX8/m0;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 544
    .line 545
    .line 546
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 547
    .line 548
    .line 549
    iput-object v1, v4, Lcom/apple/android/music/u1;->l:LX8/U;

    .line 550
    .line 551
    goto :goto_8

    .line 552
    :cond_13
    move-object/from16 v16, v5

    .line 553
    .line 554
    move-object/from16 v17, v7

    .line 555
    .line 556
    move-object/from16 v18, v8

    .line 557
    .line 558
    move-object/from16 v5, p5

    .line 559
    .line 560
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 561
    .line 562
    .line 563
    const/4 v4, 0x0

    .line 564
    :goto_8
    if-eqz v4, :cond_14

    .line 565
    .line 566
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 567
    .line 568
    .line 569
    :cond_14
    add-int/lit8 v11, v11, 0x1

    .line 570
    .line 571
    move-object/from16 v1, p1

    .line 572
    .line 573
    move-object/from16 v4, p4

    .line 574
    .line 575
    move-object/from16 v5, v16

    .line 576
    .line 577
    move-object/from16 v7, v17

    .line 578
    .line 579
    move-object/from16 v8, v18

    .line 580
    .line 581
    goto/16 :goto_7

    .line 582
    .line 583
    :cond_15
    invoke-virtual {v9, v3}, Lc8/a;->F(Ljava/util/ArrayList;)Lc8/a;

    .line 584
    .line 585
    .line 586
    invoke-interface {v2, v9}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 587
    .line 588
    .line 589
    :cond_16
    :goto_9
    return-void
.end method

.method public final b(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/room/MultiRoomEpoxyController;ILjava/lang/String;Ljava/lang/String;)V
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move/from16 v2, p3

    .line 6
    .line 7
    move-object/from16 v3, p4

    .line 8
    .line 9
    move-object/from16 v5, p1

    .line 10
    .line 11
    check-cast v5, Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 12
    .line 13
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 14
    .line 15
    .line 16
    move-result-object v6

    .line 17
    if-eqz v6, :cond_0

    .line 18
    .line 19
    const-string v8, "contents"

    .line 20
    .line 21
    invoke-interface {v6, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v6

    .line 25
    check-cast v6, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 26
    .line 27
    if-eqz v6, :cond_0

    .line 28
    .line 29
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 30
    .line 31
    .line 32
    move-result-object v6

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 v6, 0x0

    .line 35
    :goto_0
    if-eqz v6, :cond_1

    .line 36
    .line 37
    invoke-static {v6}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v8

    .line 41
    check-cast v8, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 42
    .line 43
    if-eqz v8, :cond_1

    .line 44
    .line 45
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 46
    .line 47
    .line 48
    move-result v8

    .line 49
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 50
    .line 51
    .line 52
    move-result-object v8

    .line 53
    goto :goto_1

    .line 54
    :cond_1
    const/4 v8, 0x0

    .line 55
    :goto_1
    iget-object v9, v0, LX8/m0;->a:Le/i;

    .line 56
    .line 57
    invoke-virtual {v9}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 58
    .line 59
    .line 60
    move-result-object v10

    .line 61
    const v11, 0x7f050015

    .line 62
    .line 63
    .line 64
    invoke-virtual {v10, v11}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 65
    .line 66
    .line 67
    move-result v10

    .line 68
    iget v11, v0, LX8/m0;->d:I

    .line 69
    .line 70
    if-nez v8, :cond_2

    .line 71
    .line 72
    goto :goto_3

    .line 73
    :cond_2
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    .line 74
    .line 75
    .line 76
    move-result v12

    .line 77
    const/4 v13, 0x6

    .line 78
    if-ne v12, v13, :cond_8

    .line 79
    .line 80
    if-eqz v10, :cond_15

    .line 81
    .line 82
    if-eqz v3, :cond_15

    .line 83
    .line 84
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 85
    .line 86
    .line 87
    move-result v8

    .line 88
    const v10, -0x4086da1f

    .line 89
    .line 90
    .line 91
    if-eq v8, v10, :cond_6

    .line 92
    .line 93
    const v10, -0x4419a6

    .line 94
    .line 95
    .line 96
    if-eq v8, v10, :cond_4

    .line 97
    .line 98
    const v10, 0x409cad34

    .line 99
    .line 100
    .line 101
    if-eq v8, v10, :cond_3

    .line 102
    .line 103
    goto/16 :goto_a

    .line 104
    .line 105
    :cond_3
    const-string v8, "Spotlight"

    .line 106
    .line 107
    invoke-virtual {v3, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    move-result v8

    .line 111
    if-nez v8, :cond_5

    .line 112
    .line 113
    goto/16 :goto_a

    .line 114
    .line 115
    :cond_4
    const-string v8, "Spotlight+ShortCopy"

    .line 116
    .line 117
    invoke-virtual {v3, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result v8

    .line 121
    if-nez v8, :cond_5

    .line 122
    .line 123
    goto/16 :goto_a

    .line 124
    .line 125
    :cond_5
    invoke-virtual {v9}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 126
    .line 127
    .line 128
    move-result-object v8

    .line 129
    const v10, 0x7f0b0016

    .line 130
    .line 131
    .line 132
    invoke-virtual {v8, v10}, Landroid/content/res/Resources;->getInteger(I)I

    .line 133
    .line 134
    .line 135
    move-result v11

    .line 136
    goto/16 :goto_a

    .line 137
    .line 138
    :cond_6
    const-string v8, "SmallStack"

    .line 139
    .line 140
    invoke-virtual {v3, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 141
    .line 142
    .line 143
    move-result v8

    .line 144
    if-nez v8, :cond_7

    .line 145
    .line 146
    goto/16 :goto_a

    .line 147
    .line 148
    :cond_7
    :goto_2
    const/4 v11, 0x1

    .line 149
    goto/16 :goto_a

    .line 150
    .line 151
    :cond_8
    :goto_3
    if-nez v8, :cond_9

    .line 152
    .line 153
    goto :goto_4

    .line 154
    :cond_9
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    .line 155
    .line 156
    .line 157
    move-result v12

    .line 158
    const/16 v13, 0xb

    .line 159
    .line 160
    if-eq v12, v13, :cond_15

    .line 161
    .line 162
    :goto_4
    if-nez v8, :cond_a

    .line 163
    .line 164
    goto :goto_5

    .line 165
    :cond_a
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    .line 166
    .line 167
    .line 168
    move-result v12

    .line 169
    const/16 v13, 0xc

    .line 170
    .line 171
    if-eq v12, v13, :cond_15

    .line 172
    .line 173
    :goto_5
    if-nez v8, :cond_b

    .line 174
    .line 175
    goto :goto_6

    .line 176
    :cond_b
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    .line 177
    .line 178
    .line 179
    move-result v12

    .line 180
    const/16 v13, 0x21

    .line 181
    .line 182
    if-ne v12, v13, :cond_c

    .line 183
    .line 184
    goto :goto_a

    .line 185
    :cond_c
    :goto_6
    const-string v11, "Exclusive+Copy"

    .line 186
    .line 187
    const-string v12, "Exclusive"

    .line 188
    .line 189
    iget v13, v0, LX8/m0;->c:I

    .line 190
    .line 191
    if-nez v8, :cond_d

    .line 192
    .line 193
    goto :goto_8

    .line 194
    :cond_d
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    .line 195
    .line 196
    .line 197
    move-result v14

    .line 198
    const/16 v15, 0xe

    .line 199
    .line 200
    if-ne v14, v15, :cond_11

    .line 201
    .line 202
    if-eqz v10, :cond_f

    .line 203
    .line 204
    :cond_e
    :goto_7
    move v11, v13

    .line 205
    goto :goto_a

    .line 206
    :cond_f
    invoke-static {v3, v12}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 207
    .line 208
    .line 209
    move-result v8

    .line 210
    if-nez v8, :cond_7

    .line 211
    .line 212
    invoke-static {v3, v11}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 213
    .line 214
    .line 215
    move-result v8

    .line 216
    if-eqz v8, :cond_10

    .line 217
    .line 218
    goto :goto_2

    .line 219
    :cond_10
    iget v11, v0, LX8/m0;->e:I

    .line 220
    .line 221
    goto :goto_a

    .line 222
    :cond_11
    :goto_8
    if-nez v8, :cond_12

    .line 223
    .line 224
    goto :goto_9

    .line 225
    :cond_12
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    .line 226
    .line 227
    .line 228
    move-result v10

    .line 229
    const/4 v14, 0x2

    .line 230
    if-ne v10, v14, :cond_13

    .line 231
    .line 232
    invoke-static {v3, v12}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 233
    .line 234
    .line 235
    move-result v8

    .line 236
    if-nez v8, :cond_7

    .line 237
    .line 238
    invoke-static {v3, v11}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 239
    .line 240
    .line 241
    move-result v8

    .line 242
    if-eqz v8, :cond_e

    .line 243
    .line 244
    goto :goto_2

    .line 245
    :cond_13
    :goto_9
    if-nez v8, :cond_14

    .line 246
    .line 247
    goto :goto_7

    .line 248
    :cond_14
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    .line 249
    .line 250
    .line 251
    move-result v8

    .line 252
    const/16 v10, 0x9

    .line 253
    .line 254
    if-ne v8, v10, :cond_e

    .line 255
    .line 256
    invoke-static {v3, v11}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 257
    .line 258
    .line 259
    move-result v8

    .line 260
    if-nez v8, :cond_7

    .line 261
    .line 262
    invoke-static {v3, v12}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 263
    .line 264
    .line 265
    move-result v8

    .line 266
    if-eqz v8, :cond_e

    .line 267
    .line 268
    goto :goto_2

    .line 269
    :cond_15
    :goto_a
    invoke-static {v9, v5}, LX8/m0;->l(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/common/t0;

    .line 270
    .line 271
    .line 272
    move-result-object v8

    .line 273
    invoke-virtual {v0, v5, v8, v11, v1}, LX8/m0;->d(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/common/t0;ILcom/airbnb/epoxy/r;)V

    .line 274
    .line 275
    .line 276
    if-eqz v6, :cond_1a

    .line 277
    .line 278
    new-instance v10, Lc8/a;

    .line 279
    .line 280
    invoke-direct {v10}, Lc8/a;-><init>()V

    .line 281
    .line 282
    .line 283
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 284
    .line 285
    .line 286
    move-result-object v12

    .line 287
    new-instance v13, Ljava/lang/StringBuilder;

    .line 288
    .line 289
    const-string v14, "element:"

    .line 290
    .line 291
    invoke-direct {v13, v14}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 292
    .line 293
    .line 294
    invoke-virtual {v13, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 295
    .line 296
    .line 297
    const-string v12, ":carousel"

    .line 298
    .line 299
    invoke-virtual {v13, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 300
    .line 301
    .line 302
    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 303
    .line 304
    .line 305
    move-result-object v12

    .line 306
    invoke-virtual {v10, v12}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 307
    .line 308
    .line 309
    int-to-float v11, v11

    .line 310
    invoke-virtual {v10, v11}, Lc8/a;->G(F)Lc8/a;

    .line 311
    .line 312
    .line 313
    iget v11, v0, LX8/m0;->j:I

    .line 314
    .line 315
    invoke-virtual {v10, v11}, Lc8/a;->L(I)Lc8/a;

    .line 316
    .line 317
    .line 318
    new-instance v15, Lcom/airbnb/epoxy/Carousel$b;

    .line 319
    .line 320
    invoke-virtual {v9}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 321
    .line 322
    .line 323
    move-result-object v11

    .line 324
    const v12, 0x7f0705cc

    .line 325
    .line 326
    .line 327
    invoke-virtual {v11, v12}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 328
    .line 329
    .line 330
    move-result v17

    .line 331
    invoke-virtual {v9}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 332
    .line 333
    .line 334
    move-result-object v9

    .line 335
    const v11, 0x7f070130

    .line 336
    .line 337
    .line 338
    invoke-virtual {v9, v11}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 339
    .line 340
    .line 341
    move-result v19

    .line 342
    iget v9, v0, LX8/m0;->i:I

    .line 343
    .line 344
    iget v11, v0, LX8/m0;->h:I

    .line 345
    .line 346
    move/from16 v18, v11

    .line 347
    .line 348
    move/from16 v20, v9

    .line 349
    .line 350
    move/from16 v16, v11

    .line 351
    .line 352
    invoke-direct/range {v15 .. v20}, Lcom/airbnb/epoxy/Carousel$b;-><init>(IIIII)V

    .line 353
    .line 354
    .line 355
    invoke-virtual {v10, v15}, Lc8/a;->K(Lcom/airbnb/epoxy/Carousel$b;)V

    .line 356
    .line 357
    .line 358
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 359
    .line 360
    .line 361
    move-result-object v9

    .line 362
    invoke-virtual {v10, v9}, Lc8/a;->E(Ljava/lang/String;)Lc8/a;

    .line 363
    .line 364
    .line 365
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 366
    .line 367
    .line 368
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 369
    .line 370
    .line 371
    new-instance v9, LX8/x;

    .line 372
    .line 373
    invoke-direct {v9, v0, v5, v2}, LX8/x;-><init>(LX8/m0;Lcom/apple/android/music/mediaapi/models/EditorialElement;I)V

    .line 374
    .line 375
    .line 376
    invoke-virtual {v10, v9}, Lc8/a;->H(Lcom/airbnb/epoxy/b0;)Lc8/a;

    .line 377
    .line 378
    .line 379
    new-instance v9, LJ4/T1;

    .line 380
    .line 381
    invoke-direct {v9, v0, v5, v2}, LJ4/T1;-><init>(Ljava/lang/Object;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 382
    .line 383
    .line 384
    invoke-virtual {v10, v9}, Lc8/a;->J(Lcom/airbnb/epoxy/i0;)Lc8/a;

    .line 385
    .line 386
    .line 387
    new-instance v2, Ljava/util/ArrayList;

    .line 388
    .line 389
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 390
    .line 391
    .line 392
    array-length v9, v6

    .line 393
    const/4 v12, 0x0

    .line 394
    :goto_b
    if-ge v12, v9, :cond_19

    .line 395
    .line 396
    aget-object v13, v6, v12

    .line 397
    .line 398
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 399
    .line 400
    .line 401
    move-result-object v15

    .line 402
    if-eqz v15, :cond_17

    .line 403
    .line 404
    invoke-virtual {v0, v13, v3}, LX8/m0;->j(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)Ljava/lang/String;

    .line 405
    .line 406
    .line 407
    move-result-object v15

    .line 408
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 409
    .line 410
    .line 411
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 412
    .line 413
    .line 414
    move-result-object v16

    .line 415
    if-eqz v16, :cond_16

    .line 416
    .line 417
    invoke-virtual/range {v16 .. v16}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialNotes()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 418
    .line 419
    .line 420
    move-result-object v16

    .line 421
    if-eqz v16, :cond_16

    .line 422
    .line 423
    invoke-virtual/range {v16 .. v16}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getShort()Ljava/lang/String;

    .line 424
    .line 425
    .line 426
    :cond_16
    const/16 v16, 0x1

    .line 427
    .line 428
    new-instance v4, Lcom/apple/android/music/v1;

    .line 429
    .line 430
    invoke-direct {v4}, Lcom/apple/android/music/v1;-><init>()V

    .line 431
    .line 432
    .line 433
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 434
    .line 435
    .line 436
    move-result-object v7

    .line 437
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 438
    .line 439
    .line 440
    move-result-object v11

    .line 441
    move-object/from16 v17, v5

    .line 442
    .line 443
    new-instance v5, Ljava/lang/StringBuilder;

    .line 444
    .line 445
    invoke-direct {v5, v14}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 446
    .line 447
    .line 448
    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 449
    .line 450
    .line 451
    const-string v7, ":relationship:"

    .line 452
    .line 453
    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 454
    .line 455
    .line 456
    invoke-virtual {v5, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 457
    .line 458
    .line 459
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 460
    .line 461
    .line 462
    move-result-object v5

    .line 463
    invoke-virtual {v4, v5}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 464
    .line 465
    .line 466
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 467
    .line 468
    .line 469
    move-result-object v5

    .line 470
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 471
    .line 472
    .line 473
    iput-object v5, v4, Lcom/apple/android/music/v1;->H:Ljava/lang/String;

    .line 474
    .line 475
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 476
    .line 477
    .line 478
    move-result v5

    .line 479
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 480
    .line 481
    .line 482
    move-result-object v5

    .line 483
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 484
    .line 485
    .line 486
    iput-object v5, v4, Lcom/apple/android/music/v1;->V:Ljava/lang/Integer;

    .line 487
    .line 488
    invoke-static {v13}, Lcom/apple/android/music/i0;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/i0;

    .line 489
    .line 490
    .line 491
    move-result-object v5

    .line 492
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 493
    .line 494
    .line 495
    iput-object v5, v4, Lcom/apple/android/music/v1;->M:Lcom/apple/android/music/i0;

    .line 496
    .line 497
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 498
    .line 499
    .line 500
    move-result-object v5

    .line 501
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 502
    .line 503
    .line 504
    iput-object v5, v4, Lcom/apple/android/music/v1;->y:Ljava/lang/String;

    .line 505
    .line 506
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageAspectRatio()F

    .line 507
    .line 508
    .line 509
    move-result v5

    .line 510
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 511
    .line 512
    .line 513
    iput v5, v4, Lcom/apple/android/music/v1;->W:F

    .line 514
    .line 515
    iget-object v5, v0, LX8/m0;->f:Lq8/W2;

    .line 516
    .line 517
    move-object/from16 p1, v6

    .line 518
    .line 519
    const/4 v7, 0x0

    .line 520
    const/4 v11, 0x0

    .line 521
    invoke-virtual {v13, v7, v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;

    .line 522
    .line 523
    .line 524
    move-result-object v6

    .line 525
    invoke-virtual {v5, v6}, Lq8/W2;->b(Lcom/apple/android/music/model/ContentTypeAware;)I

    .line 526
    .line 527
    .line 528
    move-result v5

    .line 529
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 530
    .line 531
    .line 532
    move-result-object v5

    .line 533
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 534
    .line 535
    .line 536
    iput-object v5, v4, Lcom/apple/android/music/v1;->L:Ljava/lang/Integer;

    .line 537
    .line 538
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 539
    .line 540
    .line 541
    move-result-object v5

    .line 542
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 543
    .line 544
    .line 545
    iput-object v5, v4, Lcom/apple/android/music/v1;->Q:Ljava/lang/String;

    .line 546
    .line 547
    invoke-virtual {v0, v13, v3}, LX8/m0;->k(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)Ljava/lang/String;

    .line 548
    .line 549
    .line 550
    move-result-object v5

    .line 551
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 552
    .line 553
    .line 554
    iput-object v5, v4, Lcom/apple/android/music/v1;->T:Ljava/lang/String;

    .line 555
    .line 556
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 557
    .line 558
    .line 559
    iput-object v15, v4, Lcom/apple/android/music/v1;->U:Ljava/lang/String;

    .line 560
    .line 561
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 562
    .line 563
    .line 564
    move-result v5

    .line 565
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 566
    .line 567
    .line 568
    iput-boolean v5, v4, Lcom/apple/android/music/v1;->Y:Z

    .line 569
    .line 570
    invoke-static {v13}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->g(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 571
    .line 572
    .line 573
    move-result v5

    .line 574
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 575
    .line 576
    .line 577
    iput-boolean v5, v4, Lcom/apple/android/music/v1;->Z:Z

    .line 578
    .line 579
    new-instance v5, LX8/L;

    .line 580
    .line 581
    move-object/from16 v6, p5

    .line 582
    .line 583
    invoke-direct {v5, v13, v0, v8, v6}, LX8/L;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;LX8/m0;Lcom/apple/android/music/common/t0;Ljava/lang/String;)V

    .line 584
    .line 585
    .line 586
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 587
    .line 588
    .line 589
    iput-object v5, v4, Lcom/apple/android/music/v1;->k:Lcom/airbnb/epoxy/b0;

    .line 590
    .line 591
    new-instance v5, LX8/M;

    .line 592
    .line 593
    invoke-direct {v5, v0, v13}, LX8/M;-><init>(LX8/m0;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 594
    .line 595
    .line 596
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 597
    .line 598
    .line 599
    iput-object v5, v4, Lcom/apple/android/music/v1;->x:Lcom/airbnb/epoxy/i0;

    .line 600
    .line 601
    goto :goto_c

    .line 602
    :cond_17
    move-object/from16 v17, v5

    .line 603
    .line 604
    move-object/from16 p1, v6

    .line 605
    .line 606
    const/4 v7, 0x0

    .line 607
    const/4 v11, 0x0

    .line 608
    const/16 v16, 0x1

    .line 609
    .line 610
    move-object/from16 v6, p5

    .line 611
    .line 612
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 613
    .line 614
    .line 615
    move-object v4, v7

    .line 616
    :goto_c
    if-eqz v4, :cond_18

    .line 617
    .line 618
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 619
    .line 620
    .line 621
    :cond_18
    add-int/lit8 v12, v12, 0x1

    .line 622
    .line 623
    move-object/from16 v6, p1

    .line 624
    .line 625
    move-object/from16 v5, v17

    .line 626
    .line 627
    goto/16 :goto_b

    .line 628
    .line 629
    :cond_19
    invoke-virtual {v10, v2}, Lc8/a;->F(Ljava/util/ArrayList;)Lc8/a;

    .line 630
    .line 631
    .line 632
    invoke-interface {v1, v10}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 633
    .line 634
    .line 635
    :cond_1a
    return-void
.end method

.method public final d(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/common/t0;ILcom/airbnb/epoxy/r;)V
    .locals 11

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    const-string v2, "contents"

    .line 9
    .line 10
    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move-object v0, v1

    .line 24
    :goto_0
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    if-eqz v2, :cond_1

    .line 29
    .line 30
    const-string v3, "room"

    .line 31
    .line 32
    invoke-interface {v2, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    check-cast v2, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 37
    .line 38
    if-eqz v2, :cond_1

    .line 39
    .line 40
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    if-eqz v2, :cond_1

    .line 45
    .line 46
    invoke-static {v2}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    check-cast v2, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_1
    move-object v2, v1

    .line 54
    :goto_1
    if-eqz v2, :cond_3

    .line 55
    .line 56
    if-eqz v0, :cond_3

    .line 57
    .line 58
    array-length v2, v0

    .line 59
    if-nez v2, :cond_2

    .line 60
    .line 61
    goto :goto_2

    .line 62
    :cond_2
    array-length v0, v0

    .line 63
    if-le v0, p3, :cond_3

    .line 64
    .line 65
    const/4 p3, 0x1

    .line 66
    goto :goto_3

    .line 67
    :cond_3
    :goto_2
    const/4 p3, 0x0

    .line 68
    :goto_3
    sget-object v0, Lka/d;->a:Lai/t;

    .line 69
    .line 70
    iget-object v4, p0, LX8/m0;->f:Lq8/W2;

    .line 71
    .line 72
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    if-eqz v0, :cond_4

    .line 77
    .line 78
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getTitle()Lcom/apple/android/music/mediaapi/models/internals/Title;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    if-eqz v0, :cond_4

    .line 83
    .line 84
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Title;->getStringForDisplay()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    :cond_4
    move-object v8, v1

    .line 89
    invoke-static {p3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 90
    .line 91
    .line 92
    move-result-object v9

    .line 93
    iget-object v3, p0, LX8/m0;->a:Le/i;

    .line 94
    .line 95
    const/4 v6, 0x0

    .line 96
    const/4 v10, 0x1

    .line 97
    move-object v5, p1

    .line 98
    move-object v7, p2

    .line 99
    move-object v2, p4

    .line 100
    invoke-static/range {v2 .. v10}, Lka/d$a;->a(Lcom/airbnb/epoxy/r;Landroid/content/Context;Lq8/W2;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/common/S0;Ljava/lang/String;Ljava/lang/Boolean;Z)V

    .line 101
    .line 102
    .line 103
    return-void
.end method

.method public final e(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/room/MultiRoomEpoxyController;Ljava/lang/String;)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    const/4 v4, 0x1

    .line 10
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 11
    .line 12
    .line 13
    move-result-object v5

    .line 14
    if-eqz v5, :cond_0

    .line 15
    .line 16
    const-string v7, "contents"

    .line 17
    .line 18
    invoke-interface {v5, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v5

    .line 22
    check-cast v5, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 23
    .line 24
    if-eqz v5, :cond_0

    .line 25
    .line 26
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 27
    .line 28
    .line 29
    move-result-object v5

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/4 v5, 0x0

    .line 32
    :goto_0
    const/4 v7, 0x0

    .line 33
    if-eqz v5, :cond_1

    .line 34
    .line 35
    array-length v8, v5

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    move v8, v7

    .line 38
    :goto_1
    if-ge v8, v4, :cond_2

    .line 39
    .line 40
    goto/16 :goto_4

    .line 41
    .line 42
    :cond_2
    iget-object v8, v0, LX8/m0;->a:Le/i;

    .line 43
    .line 44
    invoke-static {v8, v1}, LX8/m0;->l(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/common/t0;

    .line 45
    .line 46
    .line 47
    move-result-object v9

    .line 48
    check-cast v1, Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 49
    .line 50
    iget v10, v0, LX8/m0;->b:I

    .line 51
    .line 52
    invoke-virtual {v0, v1, v9, v10, v2}, LX8/m0;->d(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/common/t0;ILcom/airbnb/epoxy/r;)V

    .line 53
    .line 54
    .line 55
    if-eqz v5, :cond_4

    .line 56
    .line 57
    array-length v1, v5

    .line 58
    move v10, v7

    .line 59
    :goto_2
    if-ge v10, v1, :cond_4

    .line 60
    .line 61
    aget-object v11, v5, v10

    .line 62
    .line 63
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 64
    .line 65
    .line 66
    move-result-object v12

    .line 67
    if-eqz v12, :cond_3

    .line 68
    .line 69
    invoke-virtual {v0, v11, v3}, LX8/m0;->j(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v12

    .line 73
    invoke-virtual {v0, v11, v3}, LX8/m0;->k(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 77
    .line 78
    .line 79
    new-instance v13, Lcom/apple/android/music/t1;

    .line 80
    .line 81
    invoke-direct {v13}, Lcom/apple/android/music/t1;-><init>()V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v14

    .line 88
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v15

    .line 92
    move/from16 v16, v4

    .line 93
    .line 94
    new-instance v4, Ljava/lang/StringBuilder;

    .line 95
    .line 96
    const-string v6, "element:"

    .line 97
    .line 98
    invoke-direct {v4, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v4, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    const-string v6, ":relationship:"

    .line 105
    .line 106
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    invoke-virtual {v4, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v4

    .line 116
    invoke-virtual {v13, v4}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v4

    .line 123
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 124
    .line 125
    .line 126
    iput-object v4, v13, Lcom/apple/android/music/t1;->y:Ljava/lang/String;

    .line 127
    .line 128
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 129
    .line 130
    .line 131
    move-result v4

    .line 132
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 133
    .line 134
    .line 135
    move-result-object v4

    .line 136
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 137
    .line 138
    .line 139
    iput-object v4, v13, Lcom/apple/android/music/t1;->U:Ljava/lang/Integer;

    .line 140
    .line 141
    invoke-static {v11}, Lcom/apple/android/music/i0;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/i0;

    .line 142
    .line 143
    .line 144
    move-result-object v4

    .line 145
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 146
    .line 147
    .line 148
    iput-object v4, v13, Lcom/apple/android/music/t1;->L:Lcom/apple/android/music/i0;

    .line 149
    .line 150
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v4

    .line 154
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 155
    .line 156
    .line 157
    iput-object v4, v13, Lcom/apple/android/music/t1;->x:Ljava/lang/String;

    .line 158
    .line 159
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageAspectRatio()F

    .line 160
    .line 161
    .line 162
    move-result v4

    .line 163
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 164
    .line 165
    .line 166
    iput v4, v13, Lcom/apple/android/music/t1;->V:F

    .line 167
    .line 168
    invoke-virtual {v8}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 169
    .line 170
    .line 171
    move-result-object v4

    .line 172
    const v6, 0x7f0700e6

    .line 173
    .line 174
    .line 175
    invoke-virtual {v4, v6}, Landroid/content/res/Resources;->getDimension(I)F

    .line 176
    .line 177
    .line 178
    move-result v4

    .line 179
    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 180
    .line 181
    .line 182
    move-result-object v4

    .line 183
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 184
    .line 185
    .line 186
    iput-object v4, v13, Lcom/apple/android/music/t1;->Z:Ljava/lang/Float;

    .line 187
    .line 188
    iget-object v4, v0, LX8/m0;->f:Lq8/W2;

    .line 189
    .line 190
    const/4 v6, 0x0

    .line 191
    invoke-virtual {v11, v6, v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;

    .line 192
    .line 193
    .line 194
    move-result-object v14

    .line 195
    invoke-virtual {v4, v14}, Lq8/W2;->b(Lcom/apple/android/music/model/ContentTypeAware;)I

    .line 196
    .line 197
    .line 198
    move-result v4

    .line 199
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 200
    .line 201
    .line 202
    move-result-object v4

    .line 203
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 204
    .line 205
    .line 206
    iput-object v4, v13, Lcom/apple/android/music/t1;->H:Ljava/lang/Integer;

    .line 207
    .line 208
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object v4

    .line 212
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 213
    .line 214
    .line 215
    iput-object v4, v13, Lcom/apple/android/music/t1;->M:Ljava/lang/String;

    .line 216
    .line 217
    invoke-virtual {v0, v11, v3}, LX8/m0;->k(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v4

    .line 221
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 222
    .line 223
    .line 224
    iput-object v4, v13, Lcom/apple/android/music/t1;->Q:Ljava/lang/String;

    .line 225
    .line 226
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 227
    .line 228
    .line 229
    iput-object v12, v13, Lcom/apple/android/music/t1;->T:Ljava/lang/String;

    .line 230
    .line 231
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 232
    .line 233
    .line 234
    move-result v4

    .line 235
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 236
    .line 237
    .line 238
    iput-boolean v4, v13, Lcom/apple/android/music/t1;->X:Z

    .line 239
    .line 240
    invoke-static {v11}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->g(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 241
    .line 242
    .line 243
    move-result v4

    .line 244
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 245
    .line 246
    .line 247
    iput-boolean v4, v13, Lcom/apple/android/music/t1;->Y:Z

    .line 248
    .line 249
    new-instance v4, LX8/y;

    .line 250
    .line 251
    invoke-direct {v4, v11, v0, v9}, LX8/y;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;LX8/m0;Lcom/apple/android/music/common/t0;)V

    .line 252
    .line 253
    .line 254
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 255
    .line 256
    .line 257
    iput-object v4, v13, Lcom/apple/android/music/t1;->k:Lcom/airbnb/epoxy/b0;

    .line 258
    .line 259
    new-instance v4, LJ4/Q0;

    .line 260
    .line 261
    invoke-direct {v4, v11, v0}, LJ4/Q0;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 262
    .line 263
    .line 264
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 265
    .line 266
    .line 267
    iput-object v4, v13, Lcom/apple/android/music/t1;->l:Lcom/airbnb/epoxy/i0;

    .line 268
    .line 269
    invoke-interface {v2, v13}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 270
    .line 271
    .line 272
    goto :goto_3

    .line 273
    :cond_3
    move/from16 v16, v4

    .line 274
    .line 275
    const/4 v6, 0x0

    .line 276
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 277
    .line 278
    .line 279
    :goto_3
    add-int/lit8 v10, v10, 0x1

    .line 280
    .line 281
    move/from16 v4, v16

    .line 282
    .line 283
    goto/16 :goto_2

    .line 284
    .line 285
    :cond_4
    :goto_4
    return-void
.end method

.method public final f(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/room/MultiRoomEpoxyController;Ljava/lang/String;Ljava/lang/String;)V
    .locals 28

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    move-object/from16 v7, p2

    .line 6
    .line 7
    move-object/from16 v8, p3

    .line 8
    .line 9
    const/4 v9, 0x1

    .line 10
    instance-of v2, v0, Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 11
    .line 12
    if-nez v2, :cond_0

    .line 13
    .line 14
    goto/16 :goto_13

    .line 15
    .line 16
    :cond_0
    iget-object v2, v1, LX8/m0;->a:Le/i;

    .line 17
    .line 18
    invoke-static {v2, v0}, LX8/m0;->l(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/common/t0;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    move-object v10, v0

    .line 23
    check-cast v10, Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 24
    .line 25
    iget v0, v1, LX8/m0;->c:I

    .line 26
    .line 27
    invoke-virtual {v1, v10, v3, v0, v7}, LX8/m0;->d(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/common/t0;ILcom/airbnb/epoxy/r;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    const-string v3, "contents"

    .line 35
    .line 36
    if-eqz v0, :cond_1

    .line 37
    .line 38
    invoke-interface {v0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    const/4 v0, 0x0

    .line 46
    :goto_0
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    const v5, 0x7f0b001e

    .line 51
    .line 52
    .line 53
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getInteger(I)I

    .line 54
    .line 55
    .line 56
    move-result v4

    .line 57
    int-to-float v4, v4

    .line 58
    if-eqz v0, :cond_2

    .line 59
    .line 60
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 61
    .line 62
    .line 63
    move-result-object v5

    .line 64
    if-eqz v5, :cond_2

    .line 65
    .line 66
    invoke-static {v5}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v5

    .line 70
    check-cast v5, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 71
    .line 72
    if-eqz v5, :cond_2

    .line 73
    .line 74
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 75
    .line 76
    .line 77
    move-result v5

    .line 78
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 79
    .line 80
    .line 81
    move-result-object v5

    .line 82
    goto :goto_1

    .line 83
    :cond_2
    const/4 v5, 0x0

    .line 84
    :goto_1
    const/16 v12, 0x9

    .line 85
    .line 86
    if-nez v5, :cond_3

    .line 87
    .line 88
    goto :goto_3

    .line 89
    :cond_3
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 90
    .line 91
    .line 92
    move-result v5

    .line 93
    if-ne v5, v12, :cond_4

    .line 94
    .line 95
    const/4 v5, 0x3

    .line 96
    :goto_2
    move v13, v5

    .line 97
    goto :goto_4

    .line 98
    :cond_4
    :goto_3
    const/4 v5, 0x4

    .line 99
    goto :goto_2

    .line 100
    :goto_4
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/EditorialElement;->getKind()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialTitle()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    if-eqz v0, :cond_5

    .line 107
    .line 108
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 109
    .line 110
    .line 111
    move-result-object v5

    .line 112
    :cond_5
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialTitle()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    invoke-static {v2, v10}, LX8/m0;->l(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/common/t0;

    .line 120
    .line 121
    .line 122
    move-result-object v5

    .line 123
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 124
    .line 125
    .line 126
    move-result-object v6

    .line 127
    if-eqz v6, :cond_6

    .line 128
    .line 129
    invoke-interface {v6, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v3

    .line 133
    check-cast v3, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 134
    .line 135
    goto :goto_5

    .line 136
    :cond_6
    const/4 v3, 0x0

    .line 137
    :goto_5
    if-eqz v3, :cond_16

    .line 138
    .line 139
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 140
    .line 141
    .line 142
    move-result-object v3

    .line 143
    if-eqz v3, :cond_16

    .line 144
    .line 145
    array-length v6, v3

    .line 146
    if-nez v6, :cond_7

    .line 147
    .line 148
    goto/16 :goto_13

    .line 149
    .line 150
    :cond_7
    new-instance v14, Lc8/a;

    .line 151
    .line 152
    invoke-direct {v14}, Lc8/a;-><init>()V

    .line 153
    .line 154
    .line 155
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v6

    .line 159
    new-instance v15, Ljava/lang/StringBuilder;

    .line 160
    .line 161
    const-string v11, "element:"

    .line 162
    .line 163
    invoke-direct {v15, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {v15, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 167
    .line 168
    .line 169
    const-string v6, ":carousel"

    .line 170
    .line 171
    invoke-virtual {v15, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 172
    .line 173
    .line 174
    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v6

    .line 178
    invoke-virtual {v14, v6}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 179
    .line 180
    .line 181
    invoke-static {v3}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    move-result-object v6

    .line 185
    check-cast v6, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 186
    .line 187
    if-eqz v6, :cond_8

    .line 188
    .line 189
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 190
    .line 191
    .line 192
    move-result v6

    .line 193
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 194
    .line 195
    .line 196
    move-result-object v6

    .line 197
    goto :goto_6

    .line 198
    :cond_8
    const/4 v6, 0x0

    .line 199
    :goto_6
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 200
    .line 201
    .line 202
    move-result-object v15

    .line 203
    const v12, 0x7f0705cc

    .line 204
    .line 205
    .line 206
    invoke-virtual {v15, v12}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 207
    .line 208
    .line 209
    move-result v19

    .line 210
    iget v12, v1, LX8/m0;->h:I

    .line 211
    .line 212
    const v15, 0x7f070194

    .line 213
    .line 214
    .line 215
    if-nez v6, :cond_9

    .line 216
    .line 217
    goto :goto_7

    .line 218
    :cond_9
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 219
    .line 220
    .line 221
    move-result v6

    .line 222
    if-ne v6, v9, :cond_a

    .line 223
    .line 224
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 225
    .line 226
    .line 227
    move-result-object v6

    .line 228
    invoke-virtual {v6, v15}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 229
    .line 230
    .line 231
    move-result v6

    .line 232
    sub-int/2addr v12, v6

    .line 233
    :cond_a
    :goto_7
    move/from16 v18, v12

    .line 234
    .line 235
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 236
    .line 237
    .line 238
    move-result-object v6

    .line 239
    invoke-virtual {v6, v15}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 240
    .line 241
    .line 242
    move-result v6

    .line 243
    iget v12, v1, LX8/m0;->j:I

    .line 244
    .line 245
    add-int/2addr v6, v12

    .line 246
    invoke-virtual {v14, v6}, Lc8/a;->L(I)Lc8/a;

    .line 247
    .line 248
    .line 249
    new-instance v17, Lcom/airbnb/epoxy/Carousel$b;

    .line 250
    .line 251
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 252
    .line 253
    .line 254
    move-result-object v2

    .line 255
    const v6, 0x7f070130

    .line 256
    .line 257
    .line 258
    invoke-virtual {v2, v6}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 259
    .line 260
    .line 261
    move-result v21

    .line 262
    iget v2, v1, LX8/m0;->h:I

    .line 263
    .line 264
    const/16 v22, 0x0

    .line 265
    .line 266
    move/from16 v20, v2

    .line 267
    .line 268
    invoke-direct/range {v17 .. v22}, Lcom/airbnb/epoxy/Carousel$b;-><init>(IIIII)V

    .line 269
    .line 270
    .line 271
    move-object/from16 v2, v17

    .line 272
    .line 273
    invoke-virtual {v14, v2}, Lc8/a;->K(Lcom/airbnb/epoxy/Carousel$b;)V

    .line 274
    .line 275
    .line 276
    invoke-virtual {v14, v13}, Lc8/a;->D(I)Lc8/a;

    .line 277
    .line 278
    .line 279
    invoke-virtual {v14, v4}, Lc8/a;->G(F)Lc8/a;

    .line 280
    .line 281
    .line 282
    new-instance v12, Ljava/util/ArrayList;

    .line 283
    .line 284
    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 285
    .line 286
    .line 287
    array-length v15, v3

    .line 288
    const/4 v2, 0x0

    .line 289
    const/4 v4, 0x0

    .line 290
    :goto_8
    if-ge v2, v15, :cond_15

    .line 291
    .line 292
    move/from16 v17, v2

    .line 293
    .line 294
    aget-object v2, v3, v17

    .line 295
    .line 296
    add-int/lit8 v18, v4, 0x1

    .line 297
    .line 298
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 299
    .line 300
    .line 301
    move-result v6

    .line 302
    const-string v9, ":relationship:"

    .line 303
    .line 304
    move-object/from16 v21, v10

    .line 305
    .line 306
    const/16 v10, 0x9

    .line 307
    .line 308
    if-ne v6, v10, :cond_c

    .line 309
    .line 310
    invoke-virtual/range {v21 .. v21}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 311
    .line 312
    .line 313
    move-result-object v6

    .line 314
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 315
    .line 316
    .line 317
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 318
    .line 319
    .line 320
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 321
    .line 322
    .line 323
    move-result-object v16

    .line 324
    invoke-static/range {v16 .. v16}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 325
    .line 326
    .line 327
    new-instance v10, Lcom/apple/android/music/G1;

    .line 328
    .line 329
    invoke-direct {v10}, Lcom/apple/android/music/G1;-><init>()V

    .line 330
    .line 331
    .line 332
    move-object/from16 v22, v0

    .line 333
    .line 334
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 335
    .line 336
    .line 337
    move-result-object v0

    .line 338
    new-instance v1, Ljava/lang/StringBuilder;

    .line 339
    .line 340
    invoke-direct {v1, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 341
    .line 342
    .line 343
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 344
    .line 345
    .line 346
    invoke-virtual {v1, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 347
    .line 348
    .line 349
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 350
    .line 351
    .line 352
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 353
    .line 354
    .line 355
    move-result-object v0

    .line 356
    invoke-virtual {v10, v0}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 357
    .line 358
    .line 359
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 360
    .line 361
    .line 362
    move-result-object v0

    .line 363
    invoke-virtual {v10}, Lcom/airbnb/epoxy/w;->t()V

    .line 364
    .line 365
    .line 366
    iput-object v0, v10, Lcom/apple/android/music/G1;->x:Ljava/lang/String;

    .line 367
    .line 368
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 369
    .line 370
    .line 371
    move-result v0

    .line 372
    invoke-virtual {v10}, Lcom/airbnb/epoxy/w;->t()V

    .line 373
    .line 374
    .line 375
    iput-boolean v0, v10, Lcom/apple/android/music/G1;->H:Z

    .line 376
    .line 377
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 378
    .line 379
    .line 380
    move-result-object v0

    .line 381
    if-eqz v0, :cond_b

    .line 382
    .line 383
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialNotes()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 384
    .line 385
    .line 386
    move-result-object v0

    .line 387
    if-eqz v0, :cond_b

    .line 388
    .line 389
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getShort()Ljava/lang/String;

    .line 390
    .line 391
    .line 392
    move-result-object v0

    .line 393
    goto :goto_9

    .line 394
    :cond_b
    const/4 v0, 0x0

    .line 395
    :goto_9
    invoke-virtual {v10}, Lcom/airbnb/epoxy/w;->t()V

    .line 396
    .line 397
    .line 398
    iput-object v0, v10, Lcom/apple/android/music/G1;->y:Ljava/lang/String;

    .line 399
    .line 400
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 401
    .line 402
    .line 403
    move-result-object v0

    .line 404
    invoke-virtual {v10}, Lcom/airbnb/epoxy/w;->t()V

    .line 405
    .line 406
    .line 407
    iput-object v0, v10, Lcom/apple/android/music/G1;->M:Ljava/lang/String;

    .line 408
    .line 409
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 410
    .line 411
    .line 412
    move-result-object v0

    .line 413
    invoke-virtual {v10}, Lcom/airbnb/epoxy/w;->t()V

    .line 414
    .line 415
    .line 416
    iput-object v0, v10, Lcom/apple/android/music/G1;->Q:Ljava/lang/String;

    .line 417
    .line 418
    rem-int/2addr v4, v13

    .line 419
    invoke-virtual {v10}, Lcom/airbnb/epoxy/w;->t()V

    .line 420
    .line 421
    .line 422
    iput v4, v10, Lcom/apple/android/music/G1;->L:I

    .line 423
    .line 424
    new-instance v0, LX8/G;

    .line 425
    .line 426
    move-object/from16 v1, p0

    .line 427
    .line 428
    move-object v4, v3

    .line 429
    move-object/from16 v3, v22

    .line 430
    .line 431
    invoke-direct/range {v0 .. v5}, LX8/G;-><init>(LX8/m0;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/common/t0;)V

    .line 432
    .line 433
    .line 434
    move-object/from16 v27, v4

    .line 435
    .line 436
    move-object v4, v0

    .line 437
    move-object/from16 v0, v27

    .line 438
    .line 439
    invoke-virtual {v10}, Lcom/airbnb/epoxy/w;->t()V

    .line 440
    .line 441
    .line 442
    iput-object v4, v10, Lcom/apple/android/music/G1;->k:LX8/G;

    .line 443
    .line 444
    new-instance v4, LI3/B;

    .line 445
    .line 446
    invoke-direct {v4, v1, v2}, LI3/B;-><init>(LX8/m0;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 447
    .line 448
    .line 449
    invoke-virtual {v10}, Lcom/airbnb/epoxy/w;->t()V

    .line 450
    .line 451
    .line 452
    iput-object v4, v10, Lcom/apple/android/music/G1;->l:LI3/B;

    .line 453
    .line 454
    move-object v4, v0

    .line 455
    move/from16 v22, v13

    .line 456
    .line 457
    const/16 v19, 0x0

    .line 458
    .line 459
    goto/16 :goto_12

    .line 460
    .line 461
    :cond_c
    move-object/from16 v27, v3

    .line 462
    .line 463
    move-object v3, v0

    .line 464
    move-object/from16 v0, v27

    .line 465
    .line 466
    invoke-virtual/range {v21 .. v21}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 467
    .line 468
    .line 469
    move-result-object v6

    .line 470
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 471
    .line 472
    .line 473
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 474
    .line 475
    .line 476
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 477
    .line 478
    .line 479
    move-result-object v10

    .line 480
    invoke-static {v10}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 481
    .line 482
    .line 483
    sget-object v10, Lcom/apple/android/music/download/controller/a;->a:Lcom/apple/android/music/download/controller/a;

    .line 484
    .line 485
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 486
    .line 487
    .line 488
    invoke-static {v2}, Lcom/apple/android/music/download/controller/a;->i(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 489
    .line 490
    .line 491
    move-result v10

    .line 492
    move/from16 v22, v13

    .line 493
    .line 494
    new-instance v13, Lcom/apple/android/music/s1;

    .line 495
    .line 496
    invoke-direct {v13}, Lcom/apple/android/music/s1;-><init>()V

    .line 497
    .line 498
    .line 499
    move-object/from16 v23, v0

    .line 500
    .line 501
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 502
    .line 503
    .line 504
    move-result-object v0

    .line 505
    move-object/from16 v24, v3

    .line 506
    .line 507
    new-instance v3, Ljava/lang/StringBuilder;

    .line 508
    .line 509
    invoke-direct {v3, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 510
    .line 511
    .line 512
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 513
    .line 514
    .line 515
    invoke-virtual {v3, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 516
    .line 517
    .line 518
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 519
    .line 520
    .line 521
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 522
    .line 523
    .line 524
    move-result-object v0

    .line 525
    invoke-virtual {v13, v0}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 526
    .line 527
    .line 528
    const-string v0, "Grid"

    .line 529
    .line 530
    invoke-static {v8, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 531
    .line 532
    .line 533
    move-result v0

    .line 534
    if-nez v0, :cond_e

    .line 535
    .line 536
    const-string v0, "Grid+ShortCopy"

    .line 537
    .line 538
    invoke-static {v8, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 539
    .line 540
    .line 541
    move-result v0

    .line 542
    if-eqz v0, :cond_d

    .line 543
    .line 544
    goto :goto_a

    .line 545
    :cond_d
    const/4 v0, 0x0

    .line 546
    goto :goto_f

    .line 547
    :cond_e
    :goto_a
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    .line 548
    .line 549
    .line 550
    move-result-object v0

    .line 551
    const-string v3, "getInstance(...)"

    .line 552
    .line 553
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 554
    .line 555
    .line 556
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 557
    .line 558
    .line 559
    move-result-object v3

    .line 560
    if-eqz v3, :cond_f

    .line 561
    .line 562
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getReleaseDate()Ljava/util/Date;

    .line 563
    .line 564
    .line 565
    move-result-object v3

    .line 566
    goto :goto_b

    .line 567
    :cond_f
    const/4 v3, 0x0

    .line 568
    :goto_b
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 569
    .line 570
    .line 571
    move-result-object v6

    .line 572
    if-eqz v6, :cond_10

    .line 573
    .line 574
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getAlbumName()Ljava/lang/String;

    .line 575
    .line 576
    .line 577
    move-result-object v6

    .line 578
    goto :goto_c

    .line 579
    :cond_10
    const/4 v6, 0x0

    .line 580
    :goto_c
    if-eqz v6, :cond_12

    .line 581
    .line 582
    if-eqz v3, :cond_12

    .line 583
    .line 584
    invoke-virtual {v0, v3}, Ljava/util/Calendar;->setTime(Ljava/util/Date;)V

    .line 585
    .line 586
    .line 587
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 588
    .line 589
    .line 590
    move-result-object v3

    .line 591
    if-eqz v3, :cond_11

    .line 592
    .line 593
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getAlbumName()Ljava/lang/String;

    .line 594
    .line 595
    .line 596
    move-result-object v3

    .line 597
    :goto_d
    const/4 v6, 0x1

    .line 598
    goto :goto_e

    .line 599
    :cond_11
    const/4 v3, 0x0

    .line 600
    goto :goto_d

    .line 601
    :goto_e
    invoke-virtual {v0, v6}, Ljava/util/Calendar;->get(I)I

    .line 602
    .line 603
    .line 604
    move-result v0

    .line 605
    new-instance v6, Ljava/lang/StringBuilder;

    .line 606
    .line 607
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 608
    .line 609
    .line 610
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 611
    .line 612
    .line 613
    const-string v3, " \u2022 "

    .line 614
    .line 615
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 616
    .line 617
    .line 618
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 619
    .line 620
    .line 621
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 622
    .line 623
    .line 624
    move-result-object v0

    .line 625
    goto :goto_f

    .line 626
    :cond_12
    if-nez v3, :cond_13

    .line 627
    .line 628
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 629
    .line 630
    .line 631
    move-result-object v0

    .line 632
    if-eqz v0, :cond_d

    .line 633
    .line 634
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getAlbumName()Ljava/lang/String;

    .line 635
    .line 636
    .line 637
    move-result-object v0

    .line 638
    goto :goto_f

    .line 639
    :cond_13
    const/4 v6, 0x1

    .line 640
    invoke-virtual {v0, v6}, Ljava/util/Calendar;->get(I)I

    .line 641
    .line 642
    .line 643
    move-result v0

    .line 644
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 645
    .line 646
    .line 647
    move-result-object v0

    .line 648
    :goto_f
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 649
    .line 650
    .line 651
    iput-object v0, v13, Lcom/apple/android/music/s1;->H:Ljava/lang/String;

    .line 652
    .line 653
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 654
    .line 655
    .line 656
    move-result-object v0

    .line 657
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 658
    .line 659
    .line 660
    iput-object v0, v13, Lcom/apple/android/music/s1;->L:Ljava/lang/String;

    .line 661
    .line 662
    invoke-virtual {v1, v2, v8}, LX8/m0;->k(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)Ljava/lang/String;

    .line 663
    .line 664
    .line 665
    move-result-object v0

    .line 666
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 667
    .line 668
    .line 669
    iput-object v0, v13, Lcom/apple/android/music/s1;->Q:Ljava/lang/String;

    .line 670
    .line 671
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 672
    .line 673
    .line 674
    move-result v0

    .line 675
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 676
    .line 677
    .line 678
    iput-boolean v0, v13, Lcom/apple/android/music/s1;->b0:Z

    .line 679
    .line 680
    invoke-static {v2}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->g(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 681
    .line 682
    .line 683
    move-result v0

    .line 684
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 685
    .line 686
    .line 687
    iput-boolean v0, v13, Lcom/apple/android/music/s1;->a0:Z

    .line 688
    .line 689
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 690
    .line 691
    .line 692
    move-result-object v0

    .line 693
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 694
    .line 695
    .line 696
    iput-object v0, v13, Lcom/apple/android/music/s1;->x:Ljava/lang/String;

    .line 697
    .line 698
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 699
    .line 700
    .line 701
    move-result-object v0

    .line 702
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 703
    .line 704
    .line 705
    iput-object v0, v13, Lcom/apple/android/music/s1;->y:Ljava/lang/String;

    .line 706
    .line 707
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 708
    .line 709
    .line 710
    const/4 v6, 0x1

    .line 711
    iput-boolean v6, v13, Lcom/apple/android/music/s1;->Y:Z

    .line 712
    .line 713
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 714
    .line 715
    .line 716
    move-result v0

    .line 717
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 718
    .line 719
    .line 720
    iput v0, v13, Lcom/apple/android/music/s1;->T:I

    .line 721
    .line 722
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 723
    .line 724
    .line 725
    move-result-object v0

    .line 726
    if-eqz v0, :cond_14

    .line 727
    .line 728
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 729
    .line 730
    .line 731
    move-result-wide v25

    .line 732
    :goto_10
    move-wide/from16 v0, v25

    .line 733
    .line 734
    goto :goto_11

    .line 735
    :cond_14
    const-wide/16 v25, 0x0

    .line 736
    .line 737
    goto :goto_10

    .line 738
    :goto_11
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 739
    .line 740
    .line 741
    iput-wide v0, v13, Lcom/apple/android/music/s1;->X:J

    .line 742
    .line 743
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 744
    .line 745
    .line 746
    iput v10, v13, Lcom/apple/android/music/s1;->V:I

    .line 747
    .line 748
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 749
    .line 750
    .line 751
    const/4 v0, 0x0

    .line 752
    iput-boolean v0, v13, Lcom/apple/android/music/s1;->Z:Z

    .line 753
    .line 754
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 755
    .line 756
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 757
    .line 758
    .line 759
    iput-object v1, v13, Lcom/apple/android/music/s1;->W:Ljava/lang/Boolean;

    .line 760
    .line 761
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageAspectRatio()F

    .line 762
    .line 763
    .line 764
    move-result v1

    .line 765
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 766
    .line 767
    .line 768
    iput v1, v13, Lcom/apple/android/music/s1;->U:F

    .line 769
    .line 770
    rem-int v4, v4, v22

    .line 771
    .line 772
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 773
    .line 774
    .line 775
    move-result-object v1

    .line 776
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 777
    .line 778
    .line 779
    iput-object v1, v13, Lcom/apple/android/music/s1;->M:Ljava/lang/Integer;

    .line 780
    .line 781
    move/from16 v19, v0

    .line 782
    .line 783
    new-instance v0, LX8/H;

    .line 784
    .line 785
    move-object/from16 v1, p0

    .line 786
    .line 787
    move-object/from16 v6, p4

    .line 788
    .line 789
    move-object/from16 v4, v23

    .line 790
    .line 791
    move-object/from16 v3, v24

    .line 792
    .line 793
    invoke-direct/range {v0 .. v6}, LX8/H;-><init>(LX8/m0;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/common/t0;Ljava/lang/String;)V

    .line 794
    .line 795
    .line 796
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 797
    .line 798
    .line 799
    iput-object v0, v13, Lcom/apple/android/music/s1;->k:Lcom/airbnb/epoxy/b0;

    .line 800
    .line 801
    new-instance v0, LA6/c;

    .line 802
    .line 803
    invoke-direct {v0, v1, v2}, LA6/c;-><init>(LX8/m0;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 804
    .line 805
    .line 806
    invoke-virtual {v13}, Lcom/airbnb/epoxy/w;->t()V

    .line 807
    .line 808
    .line 809
    iput-object v0, v13, Lcom/apple/android/music/s1;->l:Lcom/airbnb/epoxy/i0;

    .line 810
    .line 811
    move-object v10, v13

    .line 812
    :goto_12
    invoke-virtual {v12, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 813
    .line 814
    .line 815
    const/16 v20, 0x1

    .line 816
    .line 817
    add-int/lit8 v2, v17, 0x1

    .line 818
    .line 819
    move-object v0, v3

    .line 820
    move-object v3, v4

    .line 821
    move/from16 v4, v18

    .line 822
    .line 823
    move/from16 v9, v20

    .line 824
    .line 825
    move-object/from16 v10, v21

    .line 826
    .line 827
    move/from16 v13, v22

    .line 828
    .line 829
    goto/16 :goto_8

    .line 830
    .line 831
    :cond_15
    invoke-virtual {v14, v12}, Lc8/a;->F(Ljava/util/ArrayList;)Lc8/a;

    .line 832
    .line 833
    .line 834
    invoke-interface {v7, v14}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 835
    .line 836
    .line 837
    :cond_16
    :goto_13
    return-void
.end method

.method public final g(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/room/MultiRoomEpoxyController;ILjava/lang/String;)V
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move/from16 v3, p3

    .line 8
    .line 9
    move-object/from16 v4, p4

    .line 10
    .line 11
    instance-of v6, v1, Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 12
    .line 13
    if-nez v6, :cond_0

    .line 14
    .line 15
    goto/16 :goto_6

    .line 16
    .line 17
    :cond_0
    move-object v6, v1

    .line 18
    check-cast v6, Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 19
    .line 20
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 21
    .line 22
    .line 23
    move-result-object v7

    .line 24
    if-eqz v7, :cond_1

    .line 25
    .line 26
    const-string v9, "contents"

    .line 27
    .line 28
    invoke-interface {v7, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v7

    .line 32
    check-cast v7, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 33
    .line 34
    if-eqz v7, :cond_1

    .line 35
    .line 36
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 37
    .line 38
    .line 39
    move-result-object v7

    .line 40
    goto :goto_0

    .line 41
    :cond_1
    const/4 v7, 0x0

    .line 42
    :goto_0
    if-eqz v7, :cond_2

    .line 43
    .line 44
    invoke-static {v7}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v9

    .line 48
    check-cast v9, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 49
    .line 50
    if-eqz v9, :cond_2

    .line 51
    .line 52
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 53
    .line 54
    .line 55
    move-result v9

    .line 56
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 57
    .line 58
    .line 59
    move-result-object v9

    .line 60
    goto :goto_1

    .line 61
    :cond_2
    const/4 v9, 0x0

    .line 62
    :goto_1
    iget-object v10, v0, LX8/m0;->a:Le/i;

    .line 63
    .line 64
    const v11, 0x7f0b0016

    .line 65
    .line 66
    .line 67
    if-nez v9, :cond_3

    .line 68
    .line 69
    goto :goto_2

    .line 70
    :cond_3
    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    .line 71
    .line 72
    .line 73
    move-result v12

    .line 74
    const/4 v13, 0x6

    .line 75
    if-ne v12, v13, :cond_5

    .line 76
    .line 77
    const-string v12, "SmallStack"

    .line 78
    .line 79
    invoke-virtual {v4, v12}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result v12

    .line 83
    if-eqz v12, :cond_4

    .line 84
    .line 85
    const/4 v11, 0x1

    .line 86
    goto :goto_3

    .line 87
    :cond_4
    invoke-virtual {v10}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 88
    .line 89
    .line 90
    move-result-object v12

    .line 91
    invoke-virtual {v12, v11}, Landroid/content/res/Resources;->getInteger(I)I

    .line 92
    .line 93
    .line 94
    move-result v11

    .line 95
    goto :goto_3

    .line 96
    :cond_5
    :goto_2
    invoke-virtual {v10}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 97
    .line 98
    .line 99
    move-result-object v12

    .line 100
    invoke-virtual {v12, v11}, Landroid/content/res/Resources;->getInteger(I)I

    .line 101
    .line 102
    .line 103
    move-result v11

    .line 104
    :goto_3
    invoke-static {v10, v1}, LX8/m0;->l(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/common/t0;

    .line 105
    .line 106
    .line 107
    move-result-object v12

    .line 108
    invoke-virtual {v0, v6, v12, v11, v2}, LX8/m0;->d(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/common/t0;ILcom/airbnb/epoxy/r;)V

    .line 109
    .line 110
    .line 111
    if-eqz v7, :cond_9

    .line 112
    .line 113
    new-instance v13, Lc8/a;

    .line 114
    .line 115
    invoke-direct {v13}, Lc8/a;-><init>()V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v14

    .line 122
    new-instance v15, Ljava/lang/StringBuilder;

    .line 123
    .line 124
    const/16 v16, 0x1

    .line 125
    .line 126
    const-string v5, "element:"

    .line 127
    .line 128
    invoke-direct {v15, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {v15, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    const-string v14, ":carousel"

    .line 135
    .line 136
    invoke-virtual {v15, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v14

    .line 143
    invoke-virtual {v13, v14}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 144
    .line 145
    .line 146
    int-to-float v11, v11

    .line 147
    invoke-virtual {v13, v11}, Lc8/a;->G(F)Lc8/a;

    .line 148
    .line 149
    .line 150
    iget v11, v0, LX8/m0;->j:I

    .line 151
    .line 152
    invoke-virtual {v13, v11}, Lc8/a;->L(I)Lc8/a;

    .line 153
    .line 154
    .line 155
    new-instance v17, Lcom/airbnb/epoxy/Carousel$b;

    .line 156
    .line 157
    invoke-virtual {v10}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 158
    .line 159
    .line 160
    move-result-object v11

    .line 161
    const v14, 0x7f0705cc

    .line 162
    .line 163
    .line 164
    invoke-virtual {v11, v14}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 165
    .line 166
    .line 167
    move-result v19

    .line 168
    invoke-virtual {v10}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 169
    .line 170
    .line 171
    move-result-object v11

    .line 172
    const v14, 0x7f070130

    .line 173
    .line 174
    .line 175
    invoke-virtual {v11, v14}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 176
    .line 177
    .line 178
    move-result v21

    .line 179
    iget v11, v0, LX8/m0;->i:I

    .line 180
    .line 181
    iget v14, v0, LX8/m0;->h:I

    .line 182
    .line 183
    move/from16 v20, v14

    .line 184
    .line 185
    move/from16 v22, v11

    .line 186
    .line 187
    move/from16 v18, v14

    .line 188
    .line 189
    invoke-direct/range {v17 .. v22}, Lcom/airbnb/epoxy/Carousel$b;-><init>(IIIII)V

    .line 190
    .line 191
    .line 192
    move-object/from16 v11, v17

    .line 193
    .line 194
    invoke-virtual {v13, v11}, Lc8/a;->K(Lcom/airbnb/epoxy/Carousel$b;)V

    .line 195
    .line 196
    .line 197
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object v11

    .line 201
    invoke-virtual {v13, v11}, Lc8/a;->E(Ljava/lang/String;)Lc8/a;

    .line 202
    .line 203
    .line 204
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    new-instance v11, LX8/V;

    .line 211
    .line 212
    invoke-direct {v11, v0, v1, v3}, LX8/V;-><init>(LX8/m0;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 213
    .line 214
    .line 215
    invoke-virtual {v13, v11}, Lc8/a;->H(Lcom/airbnb/epoxy/b0;)Lc8/a;

    .line 216
    .line 217
    .line 218
    new-instance v11, LX8/W;

    .line 219
    .line 220
    invoke-direct {v11, v0, v1, v3}, LX8/W;-><init>(LX8/m0;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 221
    .line 222
    .line 223
    invoke-virtual {v13, v11}, Lc8/a;->J(Lcom/airbnb/epoxy/i0;)Lc8/a;

    .line 224
    .line 225
    .line 226
    new-instance v1, Ljava/util/ArrayList;

    .line 227
    .line 228
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 229
    .line 230
    .line 231
    array-length v3, v7

    .line 232
    const/4 v11, 0x0

    .line 233
    :goto_4
    if-ge v11, v3, :cond_8

    .line 234
    .line 235
    aget-object v14, v7, v11

    .line 236
    .line 237
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 238
    .line 239
    .line 240
    move-result-object v15

    .line 241
    if-eqz v15, :cond_6

    .line 242
    .line 243
    invoke-static {v14, v10, v9, v4}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->e(Lcom/apple/android/music/mediaapi/models/MediaEntity;Le/i;Ljava/lang/Integer;Ljava/lang/String;)F

    .line 244
    .line 245
    .line 246
    move-result v15

    .line 247
    invoke-static {v14, v4}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    move-result-object v8

    .line 251
    move/from16 v18, v3

    .line 252
    .line 253
    invoke-static {v14, v10, v9, v4}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->f(Lcom/apple/android/music/mediaapi/models/MediaEntity;Le/i;Ljava/lang/Integer;Ljava/lang/String;)Ljava/lang/String;

    .line 254
    .line 255
    .line 256
    move-result-object v3

    .line 257
    new-instance v4, Lcom/apple/android/music/x1;

    .line 258
    .line 259
    invoke-direct {v4}, Lcom/apple/android/music/x1;-><init>()V

    .line 260
    .line 261
    .line 262
    move-object/from16 v19, v6

    .line 263
    .line 264
    invoke-virtual/range {v19 .. v19}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 265
    .line 266
    .line 267
    move-result-object v6

    .line 268
    move-object/from16 v20, v7

    .line 269
    .line 270
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 271
    .line 272
    .line 273
    move-result-object v7

    .line 274
    move-object/from16 v21, v9

    .line 275
    .line 276
    new-instance v9, Ljava/lang/StringBuilder;

    .line 277
    .line 278
    invoke-direct {v9, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 279
    .line 280
    .line 281
    invoke-virtual {v9, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 282
    .line 283
    .line 284
    const-string v6, ":relationship:"

    .line 285
    .line 286
    invoke-virtual {v9, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 287
    .line 288
    .line 289
    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 290
    .line 291
    .line 292
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 293
    .line 294
    .line 295
    move-result-object v6

    .line 296
    invoke-virtual {v4, v6}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 297
    .line 298
    .line 299
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 300
    .line 301
    .line 302
    move-result-object v6

    .line 303
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 304
    .line 305
    .line 306
    iput-object v6, v4, Lcom/apple/android/music/x1;->y:Ljava/lang/String;

    .line 307
    .line 308
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 309
    .line 310
    .line 311
    move-result v6

    .line 312
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 313
    .line 314
    .line 315
    move-result-object v6

    .line 316
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 317
    .line 318
    .line 319
    iput-object v6, v4, Lcom/apple/android/music/x1;->T:Ljava/lang/Integer;

    .line 320
    .line 321
    invoke-static {v14}, Lcom/apple/android/music/i0;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/i0;

    .line 322
    .line 323
    .line 324
    move-result-object v6

    .line 325
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 326
    .line 327
    .line 328
    iput-object v6, v4, Lcom/apple/android/music/x1;->H:Lcom/apple/android/music/i0;

    .line 329
    .line 330
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 331
    .line 332
    .line 333
    move-result-object v6

    .line 334
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 335
    .line 336
    .line 337
    iput-object v6, v4, Lcom/apple/android/music/x1;->x:Ljava/lang/String;

    .line 338
    .line 339
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 340
    .line 341
    .line 342
    iput v15, v4, Lcom/apple/android/music/x1;->U:F

    .line 343
    .line 344
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 345
    .line 346
    .line 347
    move-result-object v6

    .line 348
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 349
    .line 350
    .line 351
    iput-object v6, v4, Lcom/apple/android/music/x1;->L:Ljava/lang/String;

    .line 352
    .line 353
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 354
    .line 355
    .line 356
    iput-object v3, v4, Lcom/apple/android/music/x1;->M:Ljava/lang/String;

    .line 357
    .line 358
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 359
    .line 360
    .line 361
    iput-object v8, v4, Lcom/apple/android/music/x1;->Q:Ljava/lang/String;

    .line 362
    .line 363
    invoke-static {v14}, Lcom/apple/android/music/i0;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/i0;

    .line 364
    .line 365
    .line 366
    move-result-object v3

    .line 367
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 368
    .line 369
    .line 370
    iput-object v3, v4, Lcom/apple/android/music/x1;->H:Lcom/apple/android/music/i0;

    .line 371
    .line 372
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 373
    .line 374
    .line 375
    move-result v3

    .line 376
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 377
    .line 378
    .line 379
    iput-boolean v3, v4, Lcom/apple/android/music/x1;->V:Z

    .line 380
    .line 381
    invoke-static {v14}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->g(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 382
    .line 383
    .line 384
    move-result v3

    .line 385
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 386
    .line 387
    .line 388
    iput-boolean v3, v4, Lcom/apple/android/music/x1;->W:Z

    .line 389
    .line 390
    new-instance v3, LX8/Z;

    .line 391
    .line 392
    invoke-direct {v3, v14, v0, v12}, LX8/Z;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;LX8/m0;Lcom/apple/android/music/common/t0;)V

    .line 393
    .line 394
    .line 395
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 396
    .line 397
    .line 398
    iput-object v3, v4, Lcom/apple/android/music/x1;->k:LX8/Z;

    .line 399
    .line 400
    new-instance v3, LX8/a0;

    .line 401
    .line 402
    invoke-direct {v3, v0, v14}, LX8/a0;-><init>(LX8/m0;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 403
    .line 404
    .line 405
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 406
    .line 407
    .line 408
    iput-object v3, v4, Lcom/apple/android/music/x1;->l:LX8/a0;

    .line 409
    .line 410
    goto :goto_5

    .line 411
    :cond_6
    move/from16 v18, v3

    .line 412
    .line 413
    move-object/from16 v19, v6

    .line 414
    .line 415
    move-object/from16 v20, v7

    .line 416
    .line 417
    move-object/from16 v21, v9

    .line 418
    .line 419
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 420
    .line 421
    .line 422
    const/4 v4, 0x0

    .line 423
    :goto_5
    if-eqz v4, :cond_7

    .line 424
    .line 425
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 426
    .line 427
    .line 428
    :cond_7
    add-int/lit8 v11, v11, 0x1

    .line 429
    .line 430
    move-object/from16 v4, p4

    .line 431
    .line 432
    move/from16 v3, v18

    .line 433
    .line 434
    move-object/from16 v6, v19

    .line 435
    .line 436
    move-object/from16 v7, v20

    .line 437
    .line 438
    move-object/from16 v9, v21

    .line 439
    .line 440
    goto/16 :goto_4

    .line 441
    .line 442
    :cond_8
    invoke-virtual {v13, v1}, Lc8/a;->F(Ljava/util/ArrayList;)Lc8/a;

    .line 443
    .line 444
    .line 445
    invoke-interface {v2, v13}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 446
    .line 447
    .line 448
    :cond_9
    :goto_6
    return-void
.end method

.method public final i(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/room/MultiRoomEpoxyController;Ljava/lang/String;)V
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 10
    .line 11
    .line 12
    move-result-object v4

    .line 13
    if-eqz v4, :cond_0

    .line 14
    .line 15
    const-string v6, "contents"

    .line 16
    .line 17
    invoke-interface {v4, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    check-cast v4, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 22
    .line 23
    if-eqz v4, :cond_0

    .line 24
    .line 25
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v4, 0x0

    .line 31
    :goto_0
    if-eqz v4, :cond_1

    .line 32
    .line 33
    invoke-static {v4}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v6

    .line 37
    check-cast v6, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 38
    .line 39
    if-eqz v6, :cond_1

    .line 40
    .line 41
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 42
    .line 43
    .line 44
    move-result v6

    .line 45
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 46
    .line 47
    .line 48
    move-result-object v6

    .line 49
    goto :goto_1

    .line 50
    :cond_1
    const/4 v6, 0x0

    .line 51
    :goto_1
    iget-object v7, v0, LX8/m0;->a:Le/i;

    .line 52
    .line 53
    if-nez v6, :cond_2

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_2
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 57
    .line 58
    .line 59
    move-result v6

    .line 60
    const/4 v8, 0x4

    .line 61
    if-ne v6, v8, :cond_3

    .line 62
    .line 63
    invoke-virtual {v7}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 64
    .line 65
    .line 66
    move-result-object v6

    .line 67
    const v8, 0x7f0b001e

    .line 68
    .line 69
    .line 70
    invoke-virtual {v6, v8}, Landroid/content/res/Resources;->getInteger(I)I

    .line 71
    .line 72
    .line 73
    move-result v6

    .line 74
    goto :goto_3

    .line 75
    :cond_3
    :goto_2
    iget v6, v0, LX8/m0;->c:I

    .line 76
    .line 77
    :goto_3
    invoke-static {v7, v1}, LX8/m0;->l(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/common/t0;

    .line 78
    .line 79
    .line 80
    move-result-object v8

    .line 81
    move-object v9, v1

    .line 82
    check-cast v9, Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 83
    .line 84
    invoke-virtual {v0, v9, v8, v6, v2}, LX8/m0;->d(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/common/t0;ILcom/airbnb/epoxy/r;)V

    .line 85
    .line 86
    .line 87
    if-eqz v4, :cond_7

    .line 88
    .line 89
    new-instance v9, LX8/l0;

    .line 90
    .line 91
    invoke-direct {v9, v0}, LX8/l0;-><init>(LX8/m0;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v10

    .line 98
    new-instance v11, Ljava/lang/StringBuilder;

    .line 99
    .line 100
    const-string v12, "element:"

    .line 101
    .line 102
    invoke-direct {v11, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    const-string v10, ":carousel"

    .line 109
    .line 110
    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v10

    .line 117
    invoke-virtual {v9, v10}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 118
    .line 119
    .line 120
    int-to-float v6, v6

    .line 121
    invoke-virtual {v9, v6}, Lc8/a;->G(F)Lc8/a;

    .line 122
    .line 123
    .line 124
    iget v6, v0, LX8/m0;->j:I

    .line 125
    .line 126
    invoke-virtual {v9, v6}, Lc8/a;->L(I)Lc8/a;

    .line 127
    .line 128
    .line 129
    new-instance v13, Lcom/airbnb/epoxy/Carousel$b;

    .line 130
    .line 131
    invoke-virtual {v7}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 132
    .line 133
    .line 134
    move-result-object v6

    .line 135
    const v10, 0x7f0705cc

    .line 136
    .line 137
    .line 138
    invoke-virtual {v6, v10}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 139
    .line 140
    .line 141
    move-result v15

    .line 142
    invoke-virtual {v7}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 143
    .line 144
    .line 145
    move-result-object v6

    .line 146
    const v7, 0x7f070130

    .line 147
    .line 148
    .line 149
    invoke-virtual {v6, v7}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 150
    .line 151
    .line 152
    move-result v17

    .line 153
    iget v6, v0, LX8/m0;->i:I

    .line 154
    .line 155
    iget v14, v0, LX8/m0;->h:I

    .line 156
    .line 157
    move/from16 v16, v14

    .line 158
    .line 159
    move/from16 v18, v6

    .line 160
    .line 161
    invoke-direct/range {v13 .. v18}, Lcom/airbnb/epoxy/Carousel$b;-><init>(IIIII)V

    .line 162
    .line 163
    .line 164
    invoke-virtual {v9, v13}, Lc8/a;->K(Lcom/airbnb/epoxy/Carousel$b;)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v6

    .line 171
    invoke-virtual {v9, v6}, Lc8/a;->E(Ljava/lang/String;)Lc8/a;

    .line 172
    .line 173
    .line 174
    new-instance v6, LE1/M;

    .line 175
    .line 176
    const/4 v7, 0x6

    .line 177
    invoke-direct {v6, v7}, LE1/M;-><init>(I)V

    .line 178
    .line 179
    .line 180
    invoke-virtual {v9, v6}, Lc8/a;->H(Lcom/airbnb/epoxy/b0;)Lc8/a;

    .line 181
    .line 182
    .line 183
    new-instance v6, LC3/b;

    .line 184
    .line 185
    const/16 v7, 0x8

    .line 186
    .line 187
    invoke-direct {v6, v7}, LC3/b;-><init>(I)V

    .line 188
    .line 189
    .line 190
    invoke-virtual {v9, v6}, Lc8/a;->J(Lcom/airbnb/epoxy/i0;)Lc8/a;

    .line 191
    .line 192
    .line 193
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    new-instance v6, Ljava/util/ArrayList;

    .line 200
    .line 201
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 202
    .line 203
    .line 204
    array-length v7, v4

    .line 205
    const/4 v10, 0x0

    .line 206
    :goto_4
    if-ge v10, v7, :cond_6

    .line 207
    .line 208
    aget-object v11, v4, v10

    .line 209
    .line 210
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 211
    .line 212
    .line 213
    move-result-object v13

    .line 214
    if-eqz v13, :cond_4

    .line 215
    .line 216
    invoke-static {v11, v3}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object v13

    .line 220
    invoke-virtual {v0, v11, v3}, LX8/m0;->k(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object v14

    .line 224
    new-instance v15, Lcom/apple/android/music/F1;

    .line 225
    .line 226
    invoke-direct {v15}, Lcom/apple/android/music/F1;-><init>()V

    .line 227
    .line 228
    .line 229
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    move-result-object v5

    .line 233
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object v1

    .line 237
    new-instance v3, Ljava/lang/StringBuilder;

    .line 238
    .line 239
    invoke-direct {v3, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 240
    .line 241
    .line 242
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 243
    .line 244
    .line 245
    const-string v5, ":relationship:"

    .line 246
    .line 247
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 248
    .line 249
    .line 250
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 251
    .line 252
    .line 253
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 254
    .line 255
    .line 256
    move-result-object v1

    .line 257
    invoke-virtual {v15, v1}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 258
    .line 259
    .line 260
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 261
    .line 262
    .line 263
    move-result-object v1

    .line 264
    invoke-virtual {v15}, Lcom/airbnb/epoxy/w;->t()V

    .line 265
    .line 266
    .line 267
    iput-object v1, v15, Lcom/apple/android/music/F1;->Q:Ljava/lang/String;

    .line 268
    .line 269
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageAspectRatio()F

    .line 270
    .line 271
    .line 272
    move-result v1

    .line 273
    invoke-virtual {v15}, Lcom/airbnb/epoxy/w;->t()V

    .line 274
    .line 275
    .line 276
    iput v1, v15, Lcom/apple/android/music/F1;->x:F

    .line 277
    .line 278
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 279
    .line 280
    .line 281
    move-result-object v1

    .line 282
    invoke-virtual {v15}, Lcom/airbnb/epoxy/w;->t()V

    .line 283
    .line 284
    .line 285
    iput-object v1, v15, Lcom/apple/android/music/F1;->y:Ljava/lang/String;

    .line 286
    .line 287
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 288
    .line 289
    .line 290
    move-result v1

    .line 291
    invoke-virtual {v15}, Lcom/airbnb/epoxy/w;->t()V

    .line 292
    .line 293
    .line 294
    iput v1, v15, Lcom/apple/android/music/F1;->M:I

    .line 295
    .line 296
    invoke-virtual {v15}, Lcom/airbnb/epoxy/w;->t()V

    .line 297
    .line 298
    .line 299
    iput-object v14, v15, Lcom/apple/android/music/F1;->H:Ljava/lang/String;

    .line 300
    .line 301
    invoke-virtual {v15}, Lcom/airbnb/epoxy/w;->t()V

    .line 302
    .line 303
    .line 304
    iput-object v13, v15, Lcom/apple/android/music/F1;->L:Ljava/lang/String;

    .line 305
    .line 306
    new-instance v1, LX8/j0;

    .line 307
    .line 308
    invoke-direct {v1, v11, v0, v8}, LX8/j0;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;LX8/m0;Lcom/apple/android/music/common/t0;)V

    .line 309
    .line 310
    .line 311
    invoke-virtual {v15}, Lcom/airbnb/epoxy/w;->t()V

    .line 312
    .line 313
    .line 314
    iput-object v1, v15, Lcom/apple/android/music/F1;->k:LX8/j0;

    .line 315
    .line 316
    new-instance v1, LX8/k0;

    .line 317
    .line 318
    invoke-direct {v1, v0, v11}, LX8/k0;-><init>(LX8/m0;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 319
    .line 320
    .line 321
    invoke-virtual {v15}, Lcom/airbnb/epoxy/w;->t()V

    .line 322
    .line 323
    .line 324
    iput-object v1, v15, Lcom/apple/android/music/F1;->l:LX8/k0;

    .line 325
    .line 326
    goto :goto_5

    .line 327
    :cond_4
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 328
    .line 329
    .line 330
    const/4 v15, 0x0

    .line 331
    :goto_5
    if-eqz v15, :cond_5

    .line 332
    .line 333
    invoke-virtual {v6, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 334
    .line 335
    .line 336
    :cond_5
    add-int/lit8 v10, v10, 0x1

    .line 337
    .line 338
    move-object/from16 v1, p1

    .line 339
    .line 340
    move-object/from16 v3, p3

    .line 341
    .line 342
    goto/16 :goto_4

    .line 343
    .line 344
    :cond_6
    invoke-virtual {v9, v6}, Lc8/a;->F(Ljava/util/ArrayList;)Lc8/a;

    .line 345
    .line 346
    .line 347
    invoke-interface {v2, v9}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 348
    .line 349
    .line 350
    :cond_7
    return-void
.end method

.method public final j(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)Ljava/lang/String;
    .locals 6

    .line 1
    iget-object p0, p0, LX8/m0;->a:Le/i;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const v0, 0x7f050015

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    const-string v0, "Default+ShortCopy"

    .line 15
    .line 16
    const-string v1, "Exclusive+ShortCopy"

    .line 17
    .line 18
    const-string v2, "Default+Copy"

    .line 19
    .line 20
    const-string v3, "Spotlight+ShortCopy"

    .line 21
    .line 22
    const-string v4, "Grid+ShortCopy"

    .line 23
    .line 24
    if-eqz p0, :cond_3

    .line 25
    .line 26
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    const/16 v5, 0x9

    .line 31
    .line 32
    if-ne p0, v5, :cond_0

    .line 33
    .line 34
    goto/16 :goto_2

    .line 35
    .line 36
    :cond_0
    if-eqz p2, :cond_7

    .line 37
    .line 38
    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    .line 39
    .line 40
    .line 41
    move-result p0

    .line 42
    sparse-switch p0, :sswitch_data_0

    .line 43
    .line 44
    .line 45
    goto/16 :goto_2

    .line 46
    .line 47
    :sswitch_0
    invoke-virtual {p2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result p0

    .line 51
    if-nez p0, :cond_1

    .line 52
    .line 53
    goto/16 :goto_2

    .line 54
    .line 55
    :sswitch_1
    invoke-virtual {p2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result p0

    .line 59
    if-nez p0, :cond_1

    .line 60
    .line 61
    goto/16 :goto_2

    .line 62
    .line 63
    :sswitch_2
    invoke-virtual {p2, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result p0

    .line 67
    if-nez p0, :cond_1

    .line 68
    .line 69
    goto/16 :goto_2

    .line 70
    .line 71
    :sswitch_3
    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result p0

    .line 75
    if-eqz p0, :cond_7

    .line 76
    .line 77
    goto :goto_0

    .line 78
    :sswitch_4
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result p0

    .line 82
    if-nez p0, :cond_1

    .line 83
    .line 84
    goto/16 :goto_2

    .line 85
    .line 86
    :cond_1
    :goto_0
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 87
    .line 88
    .line 89
    move-result p0

    .line 90
    const/4 p2, 0x6

    .line 91
    if-ne p0, p2, :cond_2

    .line 92
    .line 93
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    if-eqz p0, :cond_7

    .line 98
    .line 99
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialNotes()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    if-eqz p0, :cond_7

    .line 104
    .line 105
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getShort()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    return-object p0

    .line 110
    :cond_2
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getShortName()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    return-object p0

    .line 115
    :cond_3
    invoke-static {p2, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    move-result p0

    .line 119
    if-eqz p0, :cond_4

    .line 120
    .line 121
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 122
    .line 123
    .line 124
    move-result p0

    .line 125
    const/4 v5, 0x3

    .line 126
    if-eq p0, v5, :cond_7

    .line 127
    .line 128
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 129
    .line 130
    .line 131
    move-result p0

    .line 132
    const/4 v5, 0x5

    .line 133
    if-ne p0, v5, :cond_4

    .line 134
    .line 135
    goto :goto_2

    .line 136
    :cond_4
    const-string p0, "Exclusive+Copy"

    .line 137
    .line 138
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    move-result p0

    .line 142
    if-eqz p0, :cond_5

    .line 143
    .line 144
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 145
    .line 146
    .line 147
    move-result p0

    .line 148
    const/4 v5, 0x2

    .line 149
    if-ne p0, v5, :cond_5

    .line 150
    .line 151
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 152
    .line 153
    .line 154
    move-result-object p0

    .line 155
    if-eqz p0, :cond_7

    .line 156
    .line 157
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialNotes()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 158
    .line 159
    .line 160
    move-result-object p0

    .line 161
    if-eqz p0, :cond_7

    .line 162
    .line 163
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getShort()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object p0

    .line 167
    return-object p0

    .line 168
    :cond_5
    if-eqz p2, :cond_7

    .line 169
    .line 170
    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    .line 171
    .line 172
    .line 173
    move-result p0

    .line 174
    sparse-switch p0, :sswitch_data_1

    .line 175
    .line 176
    .line 177
    goto :goto_2

    .line 178
    :sswitch_5
    invoke-virtual {p2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 179
    .line 180
    .line 181
    move-result p0

    .line 182
    if-nez p0, :cond_6

    .line 183
    .line 184
    goto :goto_2

    .line 185
    :sswitch_6
    invoke-virtual {p2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 186
    .line 187
    .line 188
    move-result p0

    .line 189
    if-nez p0, :cond_6

    .line 190
    .line 191
    goto :goto_2

    .line 192
    :sswitch_7
    invoke-virtual {p2, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 193
    .line 194
    .line 195
    move-result p0

    .line 196
    if-nez p0, :cond_6

    .line 197
    .line 198
    goto :goto_2

    .line 199
    :sswitch_8
    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 200
    .line 201
    .line 202
    move-result p0

    .line 203
    if-eqz p0, :cond_7

    .line 204
    .line 205
    goto :goto_1

    .line 206
    :sswitch_9
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 207
    .line 208
    .line 209
    move-result p0

    .line 210
    if-nez p0, :cond_6

    .line 211
    .line 212
    goto :goto_2

    .line 213
    :cond_6
    :goto_1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 214
    .line 215
    .line 216
    move-result-object p0

    .line 217
    if-eqz p0, :cond_7

    .line 218
    .line 219
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialNotes()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 220
    .line 221
    .line 222
    move-result-object p0

    .line 223
    if-eqz p0, :cond_7

    .line 224
    .line 225
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getShort()Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object p0

    .line 229
    return-object p0

    .line 230
    :cond_7
    :goto_2
    const/4 p0, 0x0

    .line 231
    return-object p0

    .line 232
    nop

    .line 233
    :sswitch_data_0
    .sparse-switch
        -0x728adcf9 -> :sswitch_4
        -0x64d47cdc -> :sswitch_3
        -0x1fe9ab41 -> :sswitch_2
        -0x4419a6 -> :sswitch_1
        0x32eda20c -> :sswitch_0
    .end sparse-switch

    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    :sswitch_data_1
    .sparse-switch
        -0x728adcf9 -> :sswitch_9
        -0x64d47cdc -> :sswitch_8
        -0x1fe9ab41 -> :sswitch_7
        -0x4419a6 -> :sswitch_6
        0x32eda20c -> :sswitch_5
    .end sparse-switch
.end method

.method public final k(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)Ljava/lang/String;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    iget-object v0, v0, LX8/m0;->a:Le/i;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    const v3, 0x7f050015

    .line 12
    .line 13
    .line 14
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    const-string v3, "Grid+ShortCopy"

    .line 19
    .line 20
    const-string v4, "Default"

    .line 21
    .line 22
    const-string v5, "SmallStack"

    .line 23
    .line 24
    const-string v6, "Exclusive"

    .line 25
    .line 26
    const/16 v7, 0x2a

    .line 27
    .line 28
    const/16 v8, 0xe

    .line 29
    .line 30
    const/16 v9, 0x9

    .line 31
    .line 32
    const/4 v10, 0x4

    .line 33
    const/4 v11, 0x3

    .line 34
    const/4 v12, 0x2

    .line 35
    const-string v13, "Grid"

    .line 36
    .line 37
    const/4 v14, 0x1

    .line 38
    const/4 v15, 0x0

    .line 39
    if-eqz v2, :cond_7

    .line 40
    .line 41
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-eq v0, v14, :cond_6

    .line 46
    .line 47
    if-eq v0, v12, :cond_6

    .line 48
    .line 49
    if-eq v0, v11, :cond_6

    .line 50
    .line 51
    if-eq v0, v10, :cond_3

    .line 52
    .line 53
    if-eq v0, v9, :cond_2

    .line 54
    .line 55
    if-eq v0, v8, :cond_6

    .line 56
    .line 57
    if-eq v0, v7, :cond_6

    .line 58
    .line 59
    if-eqz v1, :cond_1

    .line 60
    .line 61
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    sparse-switch v0, :sswitch_data_0

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :sswitch_0
    invoke-virtual {v1, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    if-nez v0, :cond_1

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :sswitch_1
    invoke-virtual {v1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    if-nez v0, :cond_1

    .line 81
    .line 82
    goto :goto_0

    .line 83
    :sswitch_2
    invoke-virtual {v1, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    if-nez v0, :cond_1

    .line 88
    .line 89
    goto :goto_0

    .line 90
    :sswitch_3
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    if-eqz v0, :cond_0

    .line 95
    .line 96
    goto :goto_1

    .line 97
    :cond_0
    :goto_0
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    return-object v0

    .line 102
    :cond_1
    :goto_1
    return-object v15

    .line 103
    :cond_2
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    if-eqz v0, :cond_d

    .line 108
    .line 109
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialNotes()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    if-eqz v0, :cond_d

    .line 114
    .line 115
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getShort()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    return-object v0

    .line 120
    :cond_3
    invoke-static {v1, v13}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    move-result v0

    .line 124
    if-eqz v0, :cond_4

    .line 125
    .line 126
    goto/16 :goto_4

    .line 127
    .line 128
    :cond_4
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    move-result v0

    .line 132
    if-eqz v0, :cond_5

    .line 133
    .line 134
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    if-eqz v0, :cond_d

    .line 139
    .line 140
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialNotes()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    if-eqz v0, :cond_d

    .line 145
    .line 146
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getShort()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    return-object v0

    .line 151
    :cond_5
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    return-object v0

    .line 156
    :cond_6
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    return-object v0

    .line 161
    :cond_7
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 162
    .line 163
    .line 164
    move-result v2

    .line 165
    if-eq v2, v9, :cond_c

    .line 166
    .line 167
    const/16 v3, 0x1b

    .line 168
    .line 169
    if-eq v2, v3, :cond_a

    .line 170
    .line 171
    const/16 v9, 0x21

    .line 172
    .line 173
    if-eq v2, v9, :cond_b

    .line 174
    .line 175
    if-eq v2, v7, :cond_a

    .line 176
    .line 177
    if-eqz v1, :cond_8

    .line 178
    .line 179
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 180
    .line 181
    .line 182
    move-result v0

    .line 183
    sparse-switch v0, :sswitch_data_1

    .line 184
    .line 185
    .line 186
    goto :goto_2

    .line 187
    :sswitch_4
    invoke-virtual {v1, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 188
    .line 189
    .line 190
    move-result v0

    .line 191
    if-nez v0, :cond_8

    .line 192
    .line 193
    goto :goto_2

    .line 194
    :sswitch_5
    invoke-virtual {v1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 195
    .line 196
    .line 197
    move-result v0

    .line 198
    if-nez v0, :cond_8

    .line 199
    .line 200
    goto :goto_2

    .line 201
    :sswitch_6
    invoke-virtual {v1, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 202
    .line 203
    .line 204
    move-result v0

    .line 205
    if-nez v0, :cond_8

    .line 206
    .line 207
    goto :goto_2

    .line 208
    :sswitch_7
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 209
    .line 210
    .line 211
    move-result v0

    .line 212
    if-eqz v0, :cond_9

    .line 213
    .line 214
    :cond_8
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 215
    .line 216
    .line 217
    move-result v0

    .line 218
    if-eq v0, v14, :cond_9

    .line 219
    .line 220
    if-eq v0, v12, :cond_9

    .line 221
    .line 222
    if-eq v0, v11, :cond_9

    .line 223
    .line 224
    if-eq v0, v10, :cond_9

    .line 225
    .line 226
    const/4 v1, 0x5

    .line 227
    if-eq v0, v1, :cond_9

    .line 228
    .line 229
    if-eq v0, v8, :cond_9

    .line 230
    .line 231
    if-eq v0, v3, :cond_9

    .line 232
    .line 233
    goto :goto_4

    .line 234
    :cond_9
    :goto_2
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    .line 235
    .line 236
    .line 237
    move-result-object v0

    .line 238
    return-object v0

    .line 239
    :cond_a
    move-object/from16 v4, p1

    .line 240
    .line 241
    goto :goto_3

    .line 242
    :cond_b
    invoke-static {v1, v13}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 243
    .line 244
    .line 245
    move-result v2

    .line 246
    if-nez v2, :cond_d

    .line 247
    .line 248
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 249
    .line 250
    .line 251
    move-result v2

    .line 252
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 253
    .line 254
    .line 255
    move-result-object v2

    .line 256
    move-object/from16 v4, p1

    .line 257
    .line 258
    invoke-static {v4, v0, v2, v1}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->f(Lcom/apple/android/music/mediaapi/models/MediaEntity;Le/i;Ljava/lang/Integer;Ljava/lang/String;)Ljava/lang/String;

    .line 259
    .line 260
    .line 261
    move-result-object v0

    .line 262
    return-object v0

    .line 263
    :goto_3
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 264
    .line 265
    .line 266
    move-result-object v0

    .line 267
    if-eqz v0, :cond_d

    .line 268
    .line 269
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtistName()Ljava/lang/String;

    .line 270
    .line 271
    .line 272
    move-result-object v0

    .line 273
    return-object v0

    .line 274
    :cond_c
    move-object/from16 v4, p1

    .line 275
    .line 276
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 277
    .line 278
    .line 279
    move-result v0

    .line 280
    if-nez v0, :cond_d

    .line 281
    .line 282
    invoke-static {v1, v13}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 283
    .line 284
    .line 285
    move-result v0

    .line 286
    if-nez v0, :cond_d

    .line 287
    .line 288
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 289
    .line 290
    .line 291
    move-result-object v0

    .line 292
    if-eqz v0, :cond_d

    .line 293
    .line 294
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialNotes()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 295
    .line 296
    .line 297
    move-result-object v0

    .line 298
    if-eqz v0, :cond_d

    .line 299
    .line 300
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getShort()Ljava/lang/String;

    .line 301
    .line 302
    .line 303
    move-result-object v0

    .line 304
    return-object v0

    .line 305
    :cond_d
    :goto_4
    return-object v15

    .line 306
    nop

    .line 307
    :sswitch_data_0
    .sparse-switch
        -0x40b391df -> :sswitch_3
        -0x4086da1f -> :sswitch_2
        -0x24062182 -> :sswitch_1
        0x21ff66 -> :sswitch_0
    .end sparse-switch

    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    :sswitch_data_1
    .sparse-switch
        -0x40b391df -> :sswitch_7
        -0x4086da1f -> :sswitch_6
        -0x24062182 -> :sswitch_5
        0x21ff66 -> :sswitch_4
    .end sparse-switch
.end method
