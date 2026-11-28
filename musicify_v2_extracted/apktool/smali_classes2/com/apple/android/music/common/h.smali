.class public final synthetic Lcom/apple/android/music/common/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/r;

.field public final synthetic b:Lcom/apple/android/music/model/CollectionItemView;

.field public final synthetic c:Landroidx/fragment/app/t;

.field public final synthetic d:Lcom/apple/android/music/model/CollectionItemView;

.field public final synthetic e:I

.field public final synthetic f:Z

.field public final synthetic g:Lcom/apple/android/music/common/actionsheet/J;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/common/r;Lcom/apple/android/music/model/CollectionItemView;Landroidx/fragment/app/t;Lcom/apple/android/music/model/CollectionItemView;IZLcom/apple/android/music/common/actionsheet/J;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/h;->a:Lcom/apple/android/music/common/r;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/h;->b:Lcom/apple/android/music/model/CollectionItemView;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/common/h;->c:Landroidx/fragment/app/t;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/common/h;->d:Lcom/apple/android/music/model/CollectionItemView;

    .line 11
    .line 12
    iput p5, p0, Lcom/apple/android/music/common/h;->e:I

    .line 13
    .line 14
    iput-boolean p6, p0, Lcom/apple/android/music/common/h;->f:Z

    .line 15
    .line 16
    iput-object p7, p0, Lcom/apple/android/music/common/h;->g:Lcom/apple/android/music/common/actionsheet/J;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, Lcom/apple/android/medialibrary/results/l;

    .line 6
    .line 7
    iget-object v2, v0, Lcom/apple/android/music/common/h;->a:Lcom/apple/android/music/common/r;

    .line 8
    .line 9
    iget-object v4, v0, Lcom/apple/android/music/common/h;->b:Lcom/apple/android/music/model/CollectionItemView;

    .line 10
    .line 11
    iget-object v3, v0, Lcom/apple/android/music/common/h;->c:Landroidx/fragment/app/t;

    .line 12
    .line 13
    iget-object v5, v0, Lcom/apple/android/music/common/h;->d:Lcom/apple/android/music/model/CollectionItemView;

    .line 14
    .line 15
    iget v6, v0, Lcom/apple/android/music/common/h;->e:I

    .line 16
    .line 17
    iget-boolean v7, v0, Lcom/apple/android/music/common/h;->f:Z

    .line 18
    .line 19
    if-eqz v1, :cond_8

    .line 20
    .line 21
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 25
    .line 26
    .line 27
    move-result v8

    .line 28
    if-lez v8, :cond_8

    .line 29
    .line 30
    const/4 v8, 0x0

    .line 31
    invoke-virtual {v1, v8}, Lcom/apple/android/medialibrary/results/l;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 32
    .line 33
    .line 34
    move-result-object v9

    .line 35
    instance-of v10, v4, Lcom/apple/android/music/model/BaseContentItem;

    .line 36
    .line 37
    if-eqz v10, :cond_7

    .line 38
    .line 39
    instance-of v10, v9, Lcom/apple/android/music/model/BaseContentItem;

    .line 40
    .line 41
    if-eqz v10, :cond_7

    .line 42
    .line 43
    invoke-interface {v4}, Lcom/apple/android/music/model/CollectionItemView;->isInLibrary()Z

    .line 44
    .line 45
    .line 46
    move-result v10

    .line 47
    move-object v11, v4

    .line 48
    check-cast v11, Lcom/apple/android/music/model/BaseContentItem;

    .line 49
    .line 50
    move-object v12, v9

    .line 51
    check-cast v12, Lcom/apple/android/music/model/BaseContentItem;

    .line 52
    .line 53
    invoke-virtual {v11, v12}, Lcom/apple/android/music/model/BaseContentItem;->uniteDataFrom(Lcom/apple/android/music/model/BaseContentItem;)V

    .line 54
    .line 55
    .line 56
    invoke-interface {v4}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 57
    .line 58
    .line 59
    move-result v12

    .line 60
    const/4 v13, 0x2

    .line 61
    const/4 v14, 0x3

    .line 62
    if-eq v12, v14, :cond_2

    .line 63
    .line 64
    invoke-interface {v4}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 65
    .line 66
    .line 67
    move-result v12

    .line 68
    const/4 v15, 0x5

    .line 69
    if-ne v12, v15, :cond_0

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_0
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 73
    .line 74
    .line 75
    move-result v8

    .line 76
    if-ne v8, v13, :cond_1

    .line 77
    .line 78
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->isArtistUploadedContent()Z

    .line 79
    .line 80
    .line 81
    move-result v8

    .line 82
    if-eqz v8, :cond_1

    .line 83
    .line 84
    instance-of v8, v4, Lcom/apple/android/music/model/BasePlaybackItem;

    .line 85
    .line 86
    if-eqz v8, :cond_1

    .line 87
    .line 88
    move-object v8, v4

    .line 89
    check-cast v8, Lcom/apple/android/music/model/BasePlaybackItem;

    .line 90
    .line 91
    const-wide/16 v9, 0x1

    .line 92
    .line 93
    invoke-virtual {v8, v9, v10}, Lcom/apple/android/music/model/BasePlaybackItem;->setIsArtistUploadedContent(J)V

    .line 94
    .line 95
    .line 96
    :cond_1
    move v8, v7

    .line 97
    const/4 v7, 0x0

    .line 98
    iget-object v10, v0, Lcom/apple/android/music/common/h;->g:Lcom/apple/android/music/common/actionsheet/J;

    .line 99
    .line 100
    const/4 v9, 0x0

    .line 101
    invoke-virtual/range {v2 .. v10}, Lcom/apple/android/music/common/r;->r0(Landroidx/fragment/app/t;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;IZZZLcom/apple/android/music/common/actionsheet/J;)V

    .line 102
    .line 103
    .line 104
    goto/16 :goto_2

    .line 105
    .line 106
    :cond_2
    :goto_0
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getLibraryContainerState()I

    .line 107
    .line 108
    .line 109
    move-result v0

    .line 110
    const/4 v12, 0x1

    .line 111
    if-ne v0, v12, :cond_3

    .line 112
    .line 113
    invoke-interface {v4, v10}, Lcom/apple/android/music/model/CollectionItemView;->setInLibrary(Z)V

    .line 114
    .line 115
    .line 116
    :cond_3
    invoke-virtual {v11}, Lcom/apple/android/music/model/BaseContentItem;->isStrictLibraryInstance()Z

    .line 117
    .line 118
    .line 119
    move-result v0

    .line 120
    if-nez v0, :cond_4

    .line 121
    .line 122
    invoke-interface {v4}, Lcom/apple/android/music/model/CollectionItemView;->getLibraryContainerState()I

    .line 123
    .line 124
    .line 125
    move-result v0

    .line 126
    if-ne v0, v13, :cond_4

    .line 127
    .line 128
    invoke-virtual/range {v2 .. v7}, Lcom/apple/android/music/common/r;->q0(Landroidx/fragment/app/t;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;IZ)V

    .line 129
    .line 130
    .line 131
    goto/16 :goto_2

    .line 132
    .line 133
    :cond_4
    invoke-virtual {v11}, Lcom/apple/android/music/model/BaseContentItem;->isStrictLibraryInstance()Z

    .line 134
    .line 135
    .line 136
    move-result v0

    .line 137
    if-nez v0, :cond_6

    .line 138
    .line 139
    invoke-interface {v4}, Lcom/apple/android/music/model/CollectionItemView;->getLibraryContainerState()I

    .line 140
    .line 141
    .line 142
    move-result v0

    .line 143
    if-ne v0, v14, :cond_5

    .line 144
    .line 145
    goto :goto_1

    .line 146
    :cond_5
    invoke-virtual/range {v2 .. v7}, Lcom/apple/android/music/common/r;->q0(Landroidx/fragment/app/t;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;IZ)V

    .line 147
    .line 148
    .line 149
    goto/16 :goto_2

    .line 150
    .line 151
    :cond_6
    :goto_1
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 152
    .line 153
    .line 154
    move-result-wide v9

    .line 155
    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 156
    .line 157
    .line 158
    move-result-object v0

    .line 159
    invoke-static {v14, v0, v8}, LF9/o;->p(ILjava/lang/Object;Z)Lzh/m;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 164
    .line 165
    .line 166
    move-result-object v8

    .line 167
    invoke-virtual {v0, v8}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    move v8, v7

    .line 172
    move-object v7, v5

    .line 173
    move-object v5, v2

    .line 174
    new-instance v2, Lcom/apple/android/music/common/p;

    .line 175
    .line 176
    move-object/from16 v16, v4

    .line 177
    .line 178
    move-object v4, v3

    .line 179
    move v3, v6

    .line 180
    move-object/from16 v6, v16

    .line 181
    .line 182
    invoke-direct/range {v2 .. v8}, Lcom/apple/android/music/common/p;-><init>(ILandroidx/fragment/app/t;Lcom/apple/android/music/common/r;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;Z)V

    .line 183
    .line 184
    .line 185
    move-object v9, v6

    .line 186
    move v6, v3

    .line 187
    move-object v3, v4

    .line 188
    move-object v4, v9

    .line 189
    move-object v9, v2

    .line 190
    move-object v2, v5

    .line 191
    move-object v5, v7

    .line 192
    move v7, v8

    .line 193
    new-instance v8, Lcom/apple/android/music/common/i;

    .line 194
    .line 195
    move-object/from16 v16, v5

    .line 196
    .line 197
    move-object v5, v2

    .line 198
    move-object v2, v8

    .line 199
    move v8, v7

    .line 200
    move-object/from16 v7, v16

    .line 201
    .line 202
    move-object/from16 v16, v4

    .line 203
    .line 204
    move-object v4, v3

    .line 205
    move v3, v6

    .line 206
    move-object/from16 v6, v16

    .line 207
    .line 208
    invoke-direct/range {v2 .. v8}, Lcom/apple/android/music/common/i;-><init>(ILandroidx/fragment/app/t;Lcom/apple/android/music/common/r;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;Z)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {v0, v9, v2}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 212
    .line 213
    .line 214
    goto :goto_2

    .line 215
    :cond_7
    invoke-interface {v4}, Lcom/apple/android/music/model/CollectionItemView;->getRecommendationId()Ljava/lang/String;

    .line 216
    .line 217
    .line 218
    move-result-object v0

    .line 219
    invoke-interface {v9, v0}, Lcom/apple/android/music/model/CollectionItemView;->setRecommendationId(Ljava/lang/String;)V

    .line 220
    .line 221
    .line 222
    move-object v4, v9

    .line 223
    invoke-virtual/range {v2 .. v7}, Lcom/apple/android/music/common/r;->q0(Landroidx/fragment/app/t;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;IZ)V

    .line 224
    .line 225
    .line 226
    goto :goto_2

    .line 227
    :cond_8
    invoke-virtual/range {v2 .. v7}, Lcom/apple/android/music/common/r;->q0(Landroidx/fragment/app/t;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;IZ)V

    .line 228
    .line 229
    .line 230
    :goto_2
    if-eqz v1, :cond_9

    .line 231
    .line 232
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 233
    .line 234
    .line 235
    :cond_9
    return-void
.end method
