.class public final LF6/g;
.super LF6/n;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LF6/n<",
        "Lcom/apple/android/medialibrary/results/l;",
        ">;"
    }
.end annotation


# instance fields
.field public f:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

.field public g:LN6/g;

.field public h:LN6/h$b;


# direct methods
.method public static u(Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;LN6/g;LE6/a;LG6/g;LE5/b;)LMh/g;
    .locals 2

    .line 1
    new-instance v0, LF6/g;

    .line 2
    .line 3
    iget-object p4, p4, LE5/b;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p4, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 6
    .line 7
    invoke-virtual {p4}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 8
    .line 9
    .line 10
    move-result p4

    .line 11
    const-string v1, "g"

    .line 12
    .line 13
    invoke-direct {v0, p4, v1, p3}, LF6/n;-><init>(ILjava/lang/String;LG6/g;)V

    .line 14
    .line 15
    .line 16
    iput-object p0, v0, LF6/g;->f:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 17
    .line 18
    iput-object p1, v0, LF6/g;->g:LN6/g;

    .line 19
    .line 20
    sget-object p0, LWh/a;->a:LOh/o;

    .line 21
    .line 22
    new-instance p0, LOh/d;

    .line 23
    .line 24
    sget-object p1, LF6/n;->e:Ljava/util/concurrent/ExecutorService;

    .line 25
    .line 26
    invoke-direct {p0, p1}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, p0}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    new-instance p1, LG6/i;

    .line 34
    .line 35
    invoke-direct {p1, v0, p2}, LG6/i;-><init>(LD6/a;LE6/a;)V

    .line 36
    .line 37
    .line 38
    new-instance p3, LMh/f;

    .line 39
    .line 40
    invoke-direct {p3, p0, p1}, LMh/f;-><init>(Lzh/m;LG6/i;)V

    .line 41
    .line 42
    .line 43
    new-instance p0, LG6/h;

    .line 44
    .line 45
    invoke-direct {p0, v0, p2}, LG6/h;-><init>(LD6/a;LE6/a;)V

    .line 46
    .line 47
    .line 48
    new-instance p1, LMh/d;

    .line 49
    .line 50
    invoke-direct {p1, p3, p0}, LMh/d;-><init>(Lzh/m;LDh/a;)V

    .line 51
    .line 52
    .line 53
    new-instance p0, LG6/j;

    .line 54
    .line 55
    invoke-direct {p0, v0, p2}, LG6/j;-><init>(LD6/a;LE6/a;)V

    .line 56
    .line 57
    .line 58
    new-instance p2, LMh/g;

    .line 59
    .line 60
    invoke-direct {p2, p1, p0}, LMh/g;-><init>(Lzh/m;LG6/j;)V

    .line 61
    .line 62
    .line 63
    return-object p2
.end method


# virtual methods
.method public final t(Lzh/o;)V
    .locals 19
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/o<",
            "-",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, LF6/g;->g:LN6/g;

    .line 6
    .line 7
    move-object v3, v2

    .line 8
    check-cast v3, LN6/h;

    .line 9
    .line 10
    iget-object v4, v3, LN6/h;->o:LN6/h$b;

    .line 11
    .line 12
    iput-object v4, v0, LF6/g;->h:LN6/h$b;

    .line 13
    .line 14
    sget-object v5, LF6/g$a;->a:[I

    .line 15
    .line 16
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 17
    .line 18
    .line 19
    move-result v4

    .line 20
    aget v4, v5, v4

    .line 21
    .line 22
    iget-object v5, v0, LF6/g;->f:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 23
    .line 24
    const-wide/16 v6, 0x0

    .line 25
    .line 26
    const/4 v8, 0x1

    .line 27
    const/4 v9, 0x0

    .line 28
    const/4 v10, 0x0

    .line 29
    packed-switch v4, :pswitch_data_0

    .line 30
    .line 31
    .line 32
    new-instance v2, LA6/b;

    .line 33
    .line 34
    new-instance v3, Ljava/lang/StringBuilder;

    .line 35
    .line 36
    const-string v4, "ERROR invalid queryType: "

    .line 37
    .line 38
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    iget-object v4, v0, LF6/g;->h:LN6/h$b;

    .line 42
    .line 43
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    invoke-direct {v2, v3}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    move-object/from16 v18, v10

    .line 54
    .line 55
    move-object v10, v2

    .line 56
    move-object/from16 v2, v18

    .line 57
    .line 58
    goto/16 :goto_3

    .line 59
    .line 60
    :pswitch_0
    invoke-virtual {v3}, LN6/h;->k()Ljava/util/List;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    invoke-interface {v3, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    check-cast v3, LM6/d;

    .line 69
    .line 70
    invoke-interface {v2}, LN6/g;->i()Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;

    .line 71
    .line 72
    .line 73
    move-result-object v4

    .line 74
    invoke-virtual {v5}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;

    .line 75
    .line 76
    .line 77
    move-result-object v5

    .line 78
    iget-object v6, v3, LM6/d;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;

    .line 79
    .line 80
    invoke-virtual {v5, v6, v4}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;->queryTVEpisodesFromSeason(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;)Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;

    .line 81
    .line 82
    .line 83
    move-result-object v5

    .line 84
    invoke-virtual {v4}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 85
    .line 86
    .line 87
    invoke-interface {v2}, LN6/g;->a()Z

    .line 88
    .line 89
    .line 90
    move-result v2

    .line 91
    invoke-virtual {v0, v3, v2}, LF6/g;->v(LM6/d;Z)Lcom/apple/android/music/model/CollectionItemView;

    .line 92
    .line 93
    .line 94
    move-result-object v3

    .line 95
    invoke-virtual {v0}, LF6/g;->w()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v4

    .line 99
    invoke-static {v5, v2, v4}, Lcom/apple/android/medialibrary/results/i;->o(Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;ZLjava/lang/String;)Lcom/apple/android/medialibrary/results/i;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    invoke-virtual {v0}, LF6/g;->w()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v4

    .line 107
    invoke-static {v3, v2, v4}, Lcom/apple/android/medialibrary/results/d;->o(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/medialibrary/results/l;Ljava/lang/String;)Lcom/apple/android/medialibrary/results/d;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    goto/16 :goto_3

    .line 112
    .line 113
    :pswitch_1
    invoke-virtual {v3}, LN6/h;->k()Ljava/util/List;

    .line 114
    .line 115
    .line 116
    move-result-object v3

    .line 117
    invoke-interface {v3, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v3

    .line 121
    check-cast v3, LM6/d;

    .line 122
    .line 123
    invoke-interface {v2}, LN6/g;->i()Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;

    .line 124
    .line 125
    .line 126
    move-result-object v4

    .line 127
    invoke-virtual {v5}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;

    .line 128
    .line 129
    .line 130
    move-result-object v5

    .line 131
    iget-object v6, v3, LM6/d;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;

    .line 132
    .line 133
    invoke-virtual {v5, v6, v4}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;->queryTVSeasonsFromShow(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;)Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;

    .line 134
    .line 135
    .line 136
    move-result-object v5

    .line 137
    invoke-virtual {v4}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 138
    .line 139
    .line 140
    invoke-interface {v2}, LN6/g;->a()Z

    .line 141
    .line 142
    .line 143
    move-result v2

    .line 144
    invoke-virtual {v0, v3, v2}, LF6/g;->v(LM6/d;Z)Lcom/apple/android/music/model/CollectionItemView;

    .line 145
    .line 146
    .line 147
    move-result-object v3

    .line 148
    invoke-virtual {v0}, LF6/g;->w()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v4

    .line 152
    invoke-static {v5, v2, v4}, Lcom/apple/android/medialibrary/results/a;->o(Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;ZLjava/lang/String;)Lcom/apple/android/medialibrary/results/a;

    .line 153
    .line 154
    .line 155
    move-result-object v2

    .line 156
    invoke-virtual {v0}, LF6/g;->w()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v4

    .line 160
    invoke-static {v3, v2, v4}, Lcom/apple/android/medialibrary/results/d;->o(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/medialibrary/results/l;Ljava/lang/String;)Lcom/apple/android/medialibrary/results/d;

    .line 161
    .line 162
    .line 163
    move-result-object v2

    .line 164
    goto/16 :goto_3

    .line 165
    .line 166
    :pswitch_2
    invoke-interface {v2}, LN6/g;->i()Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;

    .line 167
    .line 168
    .line 169
    move-result-object v3

    .line 170
    invoke-virtual {v5}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;

    .line 171
    .line 172
    .line 173
    move-result-object v4

    .line 174
    invoke-virtual {v4, v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;->queryTVSeasonsFromLibrary(Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;)Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;

    .line 175
    .line 176
    .line 177
    move-result-object v4

    .line 178
    invoke-virtual {v3}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 179
    .line 180
    .line 181
    invoke-interface {v2}, LN6/g;->a()Z

    .line 182
    .line 183
    .line 184
    move-result v2

    .line 185
    invoke-virtual {v0}, LF6/g;->w()Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v3

    .line 189
    invoke-static {v4, v2, v3}, Lcom/apple/android/medialibrary/results/a;->o(Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;ZLjava/lang/String;)Lcom/apple/android/medialibrary/results/a;

    .line 190
    .line 191
    .line 192
    move-result-object v2

    .line 193
    goto/16 :goto_3

    .line 194
    .line 195
    :pswitch_3
    invoke-interface {v2}, LN6/g;->i()Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;

    .line 196
    .line 197
    .line 198
    move-result-object v3

    .line 199
    invoke-virtual {v5}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;

    .line 200
    .line 201
    .line 202
    move-result-object v4

    .line 203
    invoke-virtual {v4, v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;->queryTVShowsFromLibrary(Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;)Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;

    .line 204
    .line 205
    .line 206
    move-result-object v4

    .line 207
    invoke-virtual {v3}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 208
    .line 209
    .line 210
    invoke-interface {v2}, LN6/g;->a()Z

    .line 211
    .line 212
    .line 213
    move-result v2

    .line 214
    invoke-virtual {v0}, LF6/g;->w()Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object v3

    .line 218
    invoke-static {v4, v2, v3}, Lcom/apple/android/medialibrary/results/b;->o(Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;ZLjava/lang/String;)Lcom/apple/android/medialibrary/results/b;

    .line 219
    .line 220
    .line 221
    move-result-object v2

    .line 222
    goto/16 :goto_3

    .line 223
    .line 224
    :pswitch_4
    new-instance v4, Lcom/apple/android/medialibrary/javanative/medialibrary/query/ItemInfoVector$ItemInfoVectorNative;

    .line 225
    .line 226
    invoke-direct {v4}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/ItemInfoVector$ItemInfoVectorNative;-><init>()V

    .line 227
    .line 228
    .line 229
    invoke-virtual {v3}, LN6/h;->k()Ljava/util/List;

    .line 230
    .line 231
    .line 232
    move-result-object v3

    .line 233
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 234
    .line 235
    .line 236
    move-result-object v3

    .line 237
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 238
    .line 239
    .line 240
    move-result v6

    .line 241
    if-eqz v6, :cond_0

    .line 242
    .line 243
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 244
    .line 245
    .line 246
    move-result-object v6

    .line 247
    check-cast v6, LM6/d;

    .line 248
    .line 249
    iget-object v6, v6, LM6/d;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;

    .line 250
    .line 251
    invoke-virtual {v4, v6}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/ItemInfoVector$ItemInfoVectorNative;->pushBack(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;)V

    .line 252
    .line 253
    .line 254
    goto :goto_0

    .line 255
    :cond_0
    invoke-interface {v2}, LN6/g;->i()Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;

    .line 256
    .line 257
    .line 258
    move-result-object v3

    .line 259
    invoke-virtual {v5}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;

    .line 260
    .line 261
    .line 262
    move-result-object v5

    .line 263
    invoke-virtual {v5, v4, v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;->queryItemsFromEntities(Lcom/apple/android/medialibrary/javanative/medialibrary/query/ItemInfoVector$ItemInfoVectorNative;Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;)Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;

    .line 264
    .line 265
    .line 266
    move-result-object v5

    .line 267
    invoke-virtual {v4}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 268
    .line 269
    .line 270
    invoke-virtual {v3}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 271
    .line 272
    .line 273
    invoke-interface {v2}, LN6/g;->a()Z

    .line 274
    .line 275
    .line 276
    move-result v2

    .line 277
    invoke-virtual {v0}, LF6/g;->w()Ljava/lang/String;

    .line 278
    .line 279
    .line 280
    move-result-object v3

    .line 281
    invoke-static {v5, v2, v3}, Lcom/apple/android/medialibrary/results/i;->o(Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;ZLjava/lang/String;)Lcom/apple/android/medialibrary/results/i;

    .line 282
    .line 283
    .line 284
    move-result-object v2

    .line 285
    goto/16 :goto_3

    .line 286
    .line 287
    :pswitch_5
    invoke-virtual {v3}, LN6/h;->k()Ljava/util/List;

    .line 288
    .line 289
    .line 290
    move-result-object v3

    .line 291
    invoke-interface {v3, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 292
    .line 293
    .line 294
    move-result-object v3

    .line 295
    check-cast v3, LM6/d;

    .line 296
    .line 297
    invoke-interface {v2}, LN6/g;->i()Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;

    .line 298
    .line 299
    .line 300
    move-result-object v4

    .line 301
    invoke-virtual {v5}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;

    .line 302
    .line 303
    .line 304
    move-result-object v5

    .line 305
    iget-object v6, v3, LM6/d;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;

    .line 306
    .line 307
    invoke-virtual {v5, v6, v4}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;->queryItemsFromComposer(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;)Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;

    .line 308
    .line 309
    .line 310
    move-result-object v5

    .line 311
    invoke-virtual {v4}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 312
    .line 313
    .line 314
    invoke-interface {v2}, LN6/g;->a()Z

    .line 315
    .line 316
    .line 317
    move-result v2

    .line 318
    invoke-virtual {v0, v3, v2}, LF6/g;->v(LM6/d;Z)Lcom/apple/android/music/model/CollectionItemView;

    .line 319
    .line 320
    .line 321
    move-result-object v3

    .line 322
    invoke-virtual {v0}, LF6/g;->w()Ljava/lang/String;

    .line 323
    .line 324
    .line 325
    move-result-object v4

    .line 326
    invoke-static {v5, v2, v4}, Lcom/apple/android/medialibrary/results/i;->o(Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;ZLjava/lang/String;)Lcom/apple/android/medialibrary/results/i;

    .line 327
    .line 328
    .line 329
    move-result-object v2

    .line 330
    invoke-virtual {v0}, LF6/g;->w()Ljava/lang/String;

    .line 331
    .line 332
    .line 333
    move-result-object v4

    .line 334
    invoke-static {v3, v2, v4}, Lcom/apple/android/medialibrary/results/d;->o(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/medialibrary/results/l;Ljava/lang/String;)Lcom/apple/android/medialibrary/results/d;

    .line 335
    .line 336
    .line 337
    move-result-object v2

    .line 338
    goto/16 :goto_3

    .line 339
    .line 340
    :pswitch_6
    invoke-virtual {v3}, LN6/h;->k()Ljava/util/List;

    .line 341
    .line 342
    .line 343
    move-result-object v3

    .line 344
    invoke-interface {v3, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 345
    .line 346
    .line 347
    move-result-object v3

    .line 348
    check-cast v3, LM6/d;

    .line 349
    .line 350
    invoke-interface {v2}, LN6/g;->i()Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;

    .line 351
    .line 352
    .line 353
    move-result-object v4

    .line 354
    invoke-virtual {v5}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;

    .line 355
    .line 356
    .line 357
    move-result-object v5

    .line 358
    iget-object v6, v3, LM6/d;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;

    .line 359
    .line 360
    invoke-virtual {v5, v6, v4}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;->queryAlbumsForComposer(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;)Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;

    .line 361
    .line 362
    .line 363
    move-result-object v5

    .line 364
    invoke-virtual {v4}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 365
    .line 366
    .line 367
    invoke-interface {v2}, LN6/g;->a()Z

    .line 368
    .line 369
    .line 370
    move-result v2

    .line 371
    invoke-virtual {v0, v3, v2}, LF6/g;->v(LM6/d;Z)Lcom/apple/android/music/model/CollectionItemView;

    .line 372
    .line 373
    .line 374
    move-result-object v3

    .line 375
    invoke-virtual {v0}, LF6/g;->w()Ljava/lang/String;

    .line 376
    .line 377
    .line 378
    move-result-object v4

    .line 379
    invoke-static {v5, v2, v4}, Lcom/apple/android/medialibrary/results/a;->o(Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;ZLjava/lang/String;)Lcom/apple/android/medialibrary/results/a;

    .line 380
    .line 381
    .line 382
    move-result-object v2

    .line 383
    invoke-virtual {v0}, LF6/g;->w()Ljava/lang/String;

    .line 384
    .line 385
    .line 386
    move-result-object v4

    .line 387
    invoke-static {v3, v2, v4}, Lcom/apple/android/medialibrary/results/d;->o(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/medialibrary/results/l;Ljava/lang/String;)Lcom/apple/android/medialibrary/results/d;

    .line 388
    .line 389
    .line 390
    move-result-object v2

    .line 391
    goto/16 :goto_3

    .line 392
    .line 393
    :pswitch_7
    invoke-virtual {v3}, LN6/h;->k()Ljava/util/List;

    .line 394
    .line 395
    .line 396
    move-result-object v3

    .line 397
    invoke-interface {v3, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 398
    .line 399
    .line 400
    move-result-object v3

    .line 401
    check-cast v3, LM6/d;

    .line 402
    .line 403
    invoke-interface {v2}, LN6/g;->i()Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;

    .line 404
    .line 405
    .line 406
    move-result-object v4

    .line 407
    invoke-virtual {v5}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;

    .line 408
    .line 409
    .line 410
    move-result-object v5

    .line 411
    iget-object v6, v3, LM6/d;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;

    .line 412
    .line 413
    invoke-virtual {v5, v6, v4}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;->queryAlbumsForGenre(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;)Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;

    .line 414
    .line 415
    .line 416
    move-result-object v5

    .line 417
    invoke-virtual {v4}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 418
    .line 419
    .line 420
    invoke-interface {v2}, LN6/g;->a()Z

    .line 421
    .line 422
    .line 423
    move-result v2

    .line 424
    invoke-virtual {v0, v3, v2}, LF6/g;->v(LM6/d;Z)Lcom/apple/android/music/model/CollectionItemView;

    .line 425
    .line 426
    .line 427
    move-result-object v3

    .line 428
    invoke-virtual {v0}, LF6/g;->w()Ljava/lang/String;

    .line 429
    .line 430
    .line 431
    move-result-object v4

    .line 432
    invoke-static {v5, v2, v4}, Lcom/apple/android/medialibrary/results/a;->o(Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;ZLjava/lang/String;)Lcom/apple/android/medialibrary/results/a;

    .line 433
    .line 434
    .line 435
    move-result-object v2

    .line 436
    invoke-virtual {v0}, LF6/g;->w()Ljava/lang/String;

    .line 437
    .line 438
    .line 439
    move-result-object v4

    .line 440
    invoke-static {v3, v2, v4}, Lcom/apple/android/medialibrary/results/d;->o(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/medialibrary/results/l;Ljava/lang/String;)Lcom/apple/android/medialibrary/results/d;

    .line 441
    .line 442
    .line 443
    move-result-object v2

    .line 444
    goto/16 :goto_3

    .line 445
    .line 446
    :pswitch_8
    invoke-virtual {v3}, LN6/h;->k()Ljava/util/List;

    .line 447
    .line 448
    .line 449
    move-result-object v3

    .line 450
    invoke-interface {v3, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 451
    .line 452
    .line 453
    move-result-object v3

    .line 454
    check-cast v3, LM6/d;

    .line 455
    .line 456
    invoke-interface {v2}, LN6/g;->i()Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;

    .line 457
    .line 458
    .line 459
    move-result-object v4

    .line 460
    invoke-virtual {v5}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;

    .line 461
    .line 462
    .line 463
    move-result-object v5

    .line 464
    iget-object v6, v3, LM6/d;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;

    .line 465
    .line 466
    invoke-virtual {v5, v6, v4}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;->queryAlbumsFromArtist(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;)Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;

    .line 467
    .line 468
    .line 469
    move-result-object v5

    .line 470
    invoke-virtual {v4}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 471
    .line 472
    .line 473
    invoke-interface {v2}, LN6/g;->a()Z

    .line 474
    .line 475
    .line 476
    move-result v2

    .line 477
    invoke-virtual {v0, v3, v2}, LF6/g;->v(LM6/d;Z)Lcom/apple/android/music/model/CollectionItemView;

    .line 478
    .line 479
    .line 480
    move-result-object v3

    .line 481
    invoke-virtual {v0}, LF6/g;->w()Ljava/lang/String;

    .line 482
    .line 483
    .line 484
    move-result-object v4

    .line 485
    invoke-static {v5, v2, v4}, Lcom/apple/android/medialibrary/results/a;->o(Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;ZLjava/lang/String;)Lcom/apple/android/medialibrary/results/a;

    .line 486
    .line 487
    .line 488
    move-result-object v2

    .line 489
    invoke-virtual {v0}, LF6/g;->w()Ljava/lang/String;

    .line 490
    .line 491
    .line 492
    move-result-object v4

    .line 493
    invoke-static {v3, v2, v4}, Lcom/apple/android/medialibrary/results/d;->o(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/medialibrary/results/l;Ljava/lang/String;)Lcom/apple/android/medialibrary/results/d;

    .line 494
    .line 495
    .line 496
    move-result-object v2

    .line 497
    goto/16 :goto_3

    .line 498
    .line 499
    :pswitch_9
    invoke-virtual {v3}, LN6/h;->k()Ljava/util/List;

    .line 500
    .line 501
    .line 502
    move-result-object v2

    .line 503
    invoke-interface {v2, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 504
    .line 505
    .line 506
    move-result-object v2

    .line 507
    check-cast v2, LM6/d;

    .line 508
    .line 509
    invoke-virtual {v5}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;

    .line 510
    .line 511
    .line 512
    move-result-object v3

    .line 513
    iget-object v2, v2, LM6/d;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;

    .line 514
    .line 515
    invoke-virtual {v3, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;->queryPlaylistItemReactions(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;)Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;

    .line 516
    .line 517
    .line 518
    move-result-object v2

    .line 519
    invoke-virtual {v0}, LF6/g;->w()Ljava/lang/String;

    .line 520
    .line 521
    .line 522
    move-result-object v3

    .line 523
    invoke-static {v2, v8, v3}, Lcom/apple/android/medialibrary/results/f;->o(Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;ZLjava/lang/String;)Lcom/apple/android/medialibrary/results/f;

    .line 524
    .line 525
    .line 526
    move-result-object v2

    .line 527
    goto/16 :goto_3

    .line 528
    .line 529
    :pswitch_a
    invoke-virtual {v3}, LN6/h;->k()Ljava/util/List;

    .line 530
    .line 531
    .line 532
    move-result-object v2

    .line 533
    invoke-interface {v2, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 534
    .line 535
    .line 536
    move-result-object v2

    .line 537
    check-cast v2, LM6/d;

    .line 538
    .line 539
    invoke-virtual {v5}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;

    .line 540
    .line 541
    .line 542
    move-result-object v3

    .line 543
    iget-object v2, v2, LM6/d;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;

    .line 544
    .line 545
    invoke-virtual {v3, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;->queryReactionsFromPlaylist(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;)Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;

    .line 546
    .line 547
    .line 548
    move-result-object v2

    .line 549
    invoke-virtual {v0}, LF6/g;->w()Ljava/lang/String;

    .line 550
    .line 551
    .line 552
    move-result-object v3

    .line 553
    invoke-static {v2, v8, v3}, Lcom/apple/android/medialibrary/results/f;->o(Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;ZLjava/lang/String;)Lcom/apple/android/medialibrary/results/f;

    .line 554
    .line 555
    .line 556
    move-result-object v2

    .line 557
    goto/16 :goto_3

    .line 558
    .line 559
    :pswitch_b
    invoke-virtual {v3}, LN6/h;->k()Ljava/util/List;

    .line 560
    .line 561
    .line 562
    move-result-object v3

    .line 563
    invoke-interface {v3, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 564
    .line 565
    .line 566
    move-result-object v3

    .line 567
    check-cast v3, LM6/d;

    .line 568
    .line 569
    invoke-interface {v2}, LN6/g;->j()Z

    .line 570
    .line 571
    .line 572
    move-result v2

    .line 573
    xor-int/2addr v2, v8

    .line 574
    invoke-virtual {v5}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;

    .line 575
    .line 576
    .line 577
    move-result-object v4

    .line 578
    iget-object v3, v3, LM6/d;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;

    .line 579
    .line 580
    invoke-virtual {v4, v3, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;->queryCollaboratorsFromPlaylist(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;Z)Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;

    .line 581
    .line 582
    .line 583
    move-result-object v2

    .line 584
    invoke-virtual {v0}, LF6/g;->w()Ljava/lang/String;

    .line 585
    .line 586
    .line 587
    move-result-object v3

    .line 588
    invoke-static {v2, v8, v3}, Lcom/apple/android/medialibrary/results/f;->o(Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;ZLjava/lang/String;)Lcom/apple/android/medialibrary/results/f;

    .line 589
    .line 590
    .line 591
    move-result-object v2

    .line 592
    goto/16 :goto_3

    .line 593
    .line 594
    :pswitch_c
    invoke-virtual {v3}, LN6/h;->k()Ljava/util/List;

    .line 595
    .line 596
    .line 597
    move-result-object v3

    .line 598
    invoke-interface {v3, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 599
    .line 600
    .line 601
    move-result-object v3

    .line 602
    check-cast v3, LM6/d;

    .line 603
    .line 604
    invoke-interface {v2}, LN6/g;->i()Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;

    .line 605
    .line 606
    .line 607
    move-result-object v4

    .line 608
    invoke-virtual {v5}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;

    .line 609
    .line 610
    .line 611
    move-result-object v5

    .line 612
    iget-object v11, v3, LM6/d;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;

    .line 613
    .line 614
    invoke-virtual {v5, v11, v4}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;->queryItemsFromPlaylist(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;)Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;

    .line 615
    .line 616
    .line 617
    move-result-object v5

    .line 618
    invoke-virtual {v4}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 619
    .line 620
    .line 621
    invoke-interface {v2}, LN6/g;->a()Z

    .line 622
    .line 623
    .line 624
    move-result v2

    .line 625
    if-eqz v5, :cond_1

    .line 626
    .line 627
    invoke-virtual {v5}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;

    .line 628
    .line 629
    .line 630
    move-result-object v4

    .line 631
    if-eqz v4, :cond_1

    .line 632
    .line 633
    invoke-virtual {v5}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;

    .line 634
    .line 635
    .line 636
    move-result-object v4

    .line 637
    invoke-virtual {v4, v9}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;->get64BitNumericProperty(I)J

    .line 638
    .line 639
    .line 640
    move-result-wide v6

    .line 641
    invoke-virtual {v5}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;

    .line 642
    .line 643
    .line 644
    move-result-object v4

    .line 645
    invoke-virtual {v4, v8}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;->get64BitNumericProperty(I)J

    .line 646
    .line 647
    .line 648
    move-result-wide v8

    .line 649
    move-wide v15, v6

    .line 650
    move-wide v6, v8

    .line 651
    goto :goto_1

    .line 652
    :cond_1
    move-wide v15, v6

    .line 653
    :goto_1
    invoke-virtual {v0, v3, v2}, LF6/g;->v(LM6/d;Z)Lcom/apple/android/music/model/CollectionItemView;

    .line 654
    .line 655
    .line 656
    move-result-object v12

    .line 657
    invoke-virtual {v0}, LF6/g;->w()Ljava/lang/String;

    .line 658
    .line 659
    .line 660
    move-result-object v3

    .line 661
    invoke-static {v5, v2, v3}, Lcom/apple/android/medialibrary/results/i;->o(Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;ZLjava/lang/String;)Lcom/apple/android/medialibrary/results/i;

    .line 662
    .line 663
    .line 664
    move-result-object v13

    .line 665
    invoke-virtual {v0}, LF6/g;->w()Ljava/lang/String;

    .line 666
    .line 667
    .line 668
    move-result-object v14

    .line 669
    long-to-int v2, v6

    .line 670
    new-instance v11, Lcom/apple/android/medialibrary/results/d;

    .line 671
    .line 672
    move/from16 v17, v2

    .line 673
    .line 674
    invoke-direct/range {v11 .. v17}, Lcom/apple/android/medialibrary/results/d;-><init>(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/medialibrary/results/l;Ljava/lang/String;JI)V

    .line 675
    .line 676
    .line 677
    :goto_2
    move-object v2, v11

    .line 678
    goto/16 :goto_3

    .line 679
    .line 680
    :pswitch_d
    invoke-virtual {v3}, LN6/h;->k()Ljava/util/List;

    .line 681
    .line 682
    .line 683
    move-result-object v3

    .line 684
    invoke-interface {v3, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 685
    .line 686
    .line 687
    move-result-object v3

    .line 688
    check-cast v3, LM6/d;

    .line 689
    .line 690
    invoke-interface {v2}, LN6/g;->i()Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;

    .line 691
    .line 692
    .line 693
    move-result-object v4

    .line 694
    invoke-virtual {v5}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;

    .line 695
    .line 696
    .line 697
    move-result-object v5

    .line 698
    iget-object v6, v3, LM6/d;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;

    .line 699
    .line 700
    invoke-virtual {v5, v6, v4}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;->queryItemsFromArtist(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;)Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;

    .line 701
    .line 702
    .line 703
    move-result-object v5

    .line 704
    invoke-virtual {v4}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 705
    .line 706
    .line 707
    invoke-interface {v2}, LN6/g;->a()Z

    .line 708
    .line 709
    .line 710
    move-result v2

    .line 711
    invoke-virtual {v0, v3, v2}, LF6/g;->v(LM6/d;Z)Lcom/apple/android/music/model/CollectionItemView;

    .line 712
    .line 713
    .line 714
    move-result-object v3

    .line 715
    invoke-virtual {v0}, LF6/g;->w()Ljava/lang/String;

    .line 716
    .line 717
    .line 718
    move-result-object v4

    .line 719
    invoke-static {v5, v2, v4}, Lcom/apple/android/medialibrary/results/i;->o(Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;ZLjava/lang/String;)Lcom/apple/android/medialibrary/results/i;

    .line 720
    .line 721
    .line 722
    move-result-object v2

    .line 723
    invoke-virtual {v0}, LF6/g;->w()Ljava/lang/String;

    .line 724
    .line 725
    .line 726
    move-result-object v4

    .line 727
    invoke-static {v3, v2, v4}, Lcom/apple/android/medialibrary/results/d;->o(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/medialibrary/results/l;Ljava/lang/String;)Lcom/apple/android/medialibrary/results/d;

    .line 728
    .line 729
    .line 730
    move-result-object v2

    .line 731
    goto/16 :goto_3

    .line 732
    .line 733
    :pswitch_e
    invoke-virtual {v3}, LN6/h;->k()Ljava/util/List;

    .line 734
    .line 735
    .line 736
    move-result-object v3

    .line 737
    invoke-interface {v3, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 738
    .line 739
    .line 740
    move-result-object v3

    .line 741
    check-cast v3, LM6/d;

    .line 742
    .line 743
    invoke-interface {v2}, LN6/g;->i()Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;

    .line 744
    .line 745
    .line 746
    move-result-object v4

    .line 747
    invoke-virtual {v5}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;

    .line 748
    .line 749
    .line 750
    move-result-object v5

    .line 751
    iget-object v8, v3, LM6/d;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;

    .line 752
    .line 753
    invoke-virtual {v5, v8, v4}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;->queryItemsFromAlbum(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;)Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;

    .line 754
    .line 755
    .line 756
    move-result-object v5

    .line 757
    invoke-virtual {v4}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 758
    .line 759
    .line 760
    invoke-interface {v2}, LN6/g;->a()Z

    .line 761
    .line 762
    .line 763
    move-result v2

    .line 764
    if-eqz v5, :cond_2

    .line 765
    .line 766
    invoke-virtual {v5}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;

    .line 767
    .line 768
    .line 769
    move-result-object v4

    .line 770
    if-eqz v4, :cond_2

    .line 771
    .line 772
    invoke-virtual {v5}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;

    .line 773
    .line 774
    .line 775
    move-result-object v4

    .line 776
    invoke-virtual {v4, v9}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;->get64BitNumericProperty(I)J

    .line 777
    .line 778
    .line 779
    move-result-wide v6

    .line 780
    :cond_2
    move-wide v15, v6

    .line 781
    invoke-virtual {v0, v3, v2}, LF6/g;->v(LM6/d;Z)Lcom/apple/android/music/model/CollectionItemView;

    .line 782
    .line 783
    .line 784
    move-result-object v12

    .line 785
    invoke-virtual {v0}, LF6/g;->w()Ljava/lang/String;

    .line 786
    .line 787
    .line 788
    move-result-object v3

    .line 789
    invoke-static {v5, v2, v3}, Lcom/apple/android/medialibrary/results/i;->o(Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;ZLjava/lang/String;)Lcom/apple/android/medialibrary/results/i;

    .line 790
    .line 791
    .line 792
    move-result-object v13

    .line 793
    invoke-virtual {v0}, LF6/g;->w()Ljava/lang/String;

    .line 794
    .line 795
    .line 796
    move-result-object v14

    .line 797
    new-instance v11, Lcom/apple/android/medialibrary/results/d;

    .line 798
    .line 799
    const/16 v17, 0x0

    .line 800
    .line 801
    invoke-direct/range {v11 .. v17}, Lcom/apple/android/medialibrary/results/d;-><init>(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/medialibrary/results/l;Ljava/lang/String;JI)V

    .line 802
    .line 803
    .line 804
    goto :goto_2

    .line 805
    :pswitch_f
    invoke-interface {v2}, LN6/g;->i()Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;

    .line 806
    .line 807
    .line 808
    move-result-object v3

    .line 809
    invoke-virtual {v5}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;

    .line 810
    .line 811
    .line 812
    move-result-object v4

    .line 813
    invoke-virtual {v4, v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;->queryComposersFromLibrary(Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;)Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;

    .line 814
    .line 815
    .line 816
    move-result-object v4

    .line 817
    invoke-virtual {v3}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 818
    .line 819
    .line 820
    invoke-interface {v2}, LN6/g;->a()Z

    .line 821
    .line 822
    .line 823
    move-result v2

    .line 824
    invoke-virtual {v0}, LF6/g;->w()Ljava/lang/String;

    .line 825
    .line 826
    .line 827
    move-result-object v3

    .line 828
    invoke-static {v4, v2, v3}, Lcom/apple/android/medialibrary/results/e;->o(Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;ZLjava/lang/String;)Lcom/apple/android/medialibrary/results/e;

    .line 829
    .line 830
    .line 831
    move-result-object v2

    .line 832
    goto/16 :goto_3

    .line 833
    .line 834
    :pswitch_10
    invoke-interface {v2}, LN6/g;->i()Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;

    .line 835
    .line 836
    .line 837
    move-result-object v3

    .line 838
    invoke-virtual {v5}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;

    .line 839
    .line 840
    .line 841
    move-result-object v4

    .line 842
    invoke-virtual {v4, v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;->queryGenresFromLibrary(Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;)Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;

    .line 843
    .line 844
    .line 845
    move-result-object v4

    .line 846
    invoke-virtual {v3}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 847
    .line 848
    .line 849
    invoke-interface {v2}, LN6/g;->a()Z

    .line 850
    .line 851
    .line 852
    move-result v2

    .line 853
    invoke-virtual {v0}, LF6/g;->w()Ljava/lang/String;

    .line 854
    .line 855
    .line 856
    move-result-object v3

    .line 857
    invoke-static {v4, v2, v3}, Lcom/apple/android/medialibrary/results/g;->o(Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;ZLjava/lang/String;)Lcom/apple/android/medialibrary/results/g;

    .line 858
    .line 859
    .line 860
    move-result-object v2

    .line 861
    goto :goto_3

    .line 862
    :pswitch_11
    invoke-interface {v2}, LN6/g;->i()Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;

    .line 863
    .line 864
    .line 865
    move-result-object v3

    .line 866
    invoke-virtual {v5}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;

    .line 867
    .line 868
    .line 869
    move-result-object v4

    .line 870
    invoke-virtual {v4, v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;->queryPlaylistsFromLibrary(Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;)Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;

    .line 871
    .line 872
    .line 873
    move-result-object v4

    .line 874
    invoke-virtual {v3}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 875
    .line 876
    .line 877
    invoke-interface {v2}, LN6/g;->a()Z

    .line 878
    .line 879
    .line 880
    move-result v2

    .line 881
    invoke-virtual {v0}, LF6/g;->w()Ljava/lang/String;

    .line 882
    .line 883
    .line 884
    move-result-object v3

    .line 885
    invoke-static {v4, v2, v3}, Lcom/apple/android/medialibrary/results/k;->o(Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;ZLjava/lang/String;)Lcom/apple/android/medialibrary/results/k;

    .line 886
    .line 887
    .line 888
    move-result-object v2

    .line 889
    goto :goto_3

    .line 890
    :pswitch_12
    invoke-interface {v2}, LN6/g;->i()Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;

    .line 891
    .line 892
    .line 893
    move-result-object v3

    .line 894
    invoke-virtual {v5}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;

    .line 895
    .line 896
    .line 897
    move-result-object v4

    .line 898
    invoke-virtual {v4, v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;->queryArtistsFromLibrary(Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;)Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;

    .line 899
    .line 900
    .line 901
    move-result-object v4

    .line 902
    invoke-virtual {v3}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 903
    .line 904
    .line 905
    invoke-interface {v2}, LN6/g;->a()Z

    .line 906
    .line 907
    .line 908
    move-result v2

    .line 909
    invoke-virtual {v0}, LF6/g;->w()Ljava/lang/String;

    .line 910
    .line 911
    .line 912
    move-result-object v3

    .line 913
    invoke-static {v4, v2, v3}, Lcom/apple/android/medialibrary/results/b;->o(Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;ZLjava/lang/String;)Lcom/apple/android/medialibrary/results/b;

    .line 914
    .line 915
    .line 916
    move-result-object v2

    .line 917
    goto :goto_3

    .line 918
    :pswitch_13
    invoke-interface {v2}, LN6/g;->i()Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;

    .line 919
    .line 920
    .line 921
    move-result-object v3

    .line 922
    invoke-virtual {v5}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;

    .line 923
    .line 924
    .line 925
    move-result-object v4

    .line 926
    invoke-virtual {v4, v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;->queryAlbumsFromLibrary(Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;)Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;

    .line 927
    .line 928
    .line 929
    move-result-object v4

    .line 930
    invoke-virtual {v3}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 931
    .line 932
    .line 933
    invoke-interface {v2}, LN6/g;->a()Z

    .line 934
    .line 935
    .line 936
    move-result v2

    .line 937
    invoke-virtual {v0}, LF6/g;->w()Ljava/lang/String;

    .line 938
    .line 939
    .line 940
    move-result-object v3

    .line 941
    invoke-static {v4, v2, v3}, Lcom/apple/android/medialibrary/results/a;->o(Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;ZLjava/lang/String;)Lcom/apple/android/medialibrary/results/a;

    .line 942
    .line 943
    .line 944
    move-result-object v2

    .line 945
    goto :goto_3

    .line 946
    :pswitch_14
    invoke-interface {v2}, LN6/g;->i()Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;

    .line 947
    .line 948
    .line 949
    move-result-object v3

    .line 950
    invoke-virtual {v5}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;

    .line 951
    .line 952
    .line 953
    move-result-object v4

    .line 954
    invoke-virtual {v4, v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;->queryItemsFromLibrary(Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;)Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;

    .line 955
    .line 956
    .line 957
    move-result-object v4

    .line 958
    invoke-virtual {v3}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 959
    .line 960
    .line 961
    invoke-interface {v2}, LN6/g;->a()Z

    .line 962
    .line 963
    .line 964
    move-result v2

    .line 965
    invoke-virtual {v0}, LF6/g;->w()Ljava/lang/String;

    .line 966
    .line 967
    .line 968
    move-result-object v3

    .line 969
    invoke-static {v4, v2, v3}, Lcom/apple/android/medialibrary/results/i;->o(Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;ZLjava/lang/String;)Lcom/apple/android/medialibrary/results/i;

    .line 970
    .line 971
    .line 972
    move-result-object v2

    .line 973
    :goto_3
    iget-object v3, v0, LF6/n;->d:LAh/b;

    .line 974
    .line 975
    invoke-interface {v3}, LAh/b;->e()Z

    .line 976
    .line 977
    .line 978
    move-result v3

    .line 979
    if-nez v3, :cond_3

    .line 980
    .line 981
    if-eqz v10, :cond_3

    .line 982
    .line 983
    invoke-interface {v1, v10}, Lzh/o;->onError(Ljava/lang/Throwable;)V

    .line 984
    .line 985
    .line 986
    return-void

    .line 987
    :cond_3
    invoke-static {v2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 988
    .line 989
    .line 990
    new-instance v3, LF6/f;

    .line 991
    .line 992
    const/4 v4, 0x0

    .line 993
    invoke-direct {v3, v2, v4}, LF6/f;-><init>(Ljava/lang/Object;I)V

    .line 994
    .line 995
    .line 996
    invoke-virtual {v0, v1, v2, v3}, LD6/a;->r(Lzh/o;Ljava/lang/Object;Ljava/lang/Runnable;)V

    .line 997
    .line 998
    .line 999
    return-void

    .line 1000
    nop

    .line 1001
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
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

.method public final v(LM6/d;Z)Lcom/apple/android/music/model/CollectionItemView;
    .locals 3

    .line 1
    new-instance v0, Lcom/apple/android/medialibrary/javanative/medialibrary/query/ItemInfoVector$ItemInfoVectorNative;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/ItemInfoVector$ItemInfoVectorNative;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object p1, p1, LM6/d;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/ItemInfoVector$ItemInfoVectorNative;->pushBack(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, LF6/g;->f:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-virtual {p0, v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;->queryEntitiesMetadata(Lcom/apple/android/medialibrary/javanative/medialibrary/query/ItemInfoVector$ItemInfoVectorNative;)Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;->resultsType()I

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    sget-object v1, Lcom/apple/android/medialibrary/results/l$a;->ITEMS:Lcom/apple/android/medialibrary/results/l$a;

    .line 41
    .line 42
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/l$a;->a()I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    const/4 v2, 0x0

    .line 47
    if-ne v1, p1, :cond_0

    .line 48
    .line 49
    invoke-static {p0, p2, v0}, Lcom/apple/android/medialibrary/results/i;->o(Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;ZLjava/lang/String;)Lcom/apple/android/medialibrary/results/i;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    goto :goto_1

    .line 54
    :cond_0
    sget-object v1, Lcom/apple/android/medialibrary/results/l$a;->ALBUMS:Lcom/apple/android/medialibrary/results/l$a;

    .line 55
    .line 56
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/l$a;->a()I

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    if-ne v1, p1, :cond_1

    .line 61
    .line 62
    invoke-static {p0, p2, v0}, Lcom/apple/android/medialibrary/results/a;->o(Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;ZLjava/lang/String;)Lcom/apple/android/medialibrary/results/a;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    goto :goto_1

    .line 67
    :cond_1
    sget-object v1, Lcom/apple/android/medialibrary/results/l$a;->ARTISTS:Lcom/apple/android/medialibrary/results/l$a;

    .line 68
    .line 69
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/l$a;->a()I

    .line 70
    .line 71
    .line 72
    move-result v1

    .line 73
    if-eq v1, p1, :cond_6

    .line 74
    .line 75
    sget-object v1, Lcom/apple/android/medialibrary/results/l$a;->ITEM_ARTIST:Lcom/apple/android/medialibrary/results/l$a;

    .line 76
    .line 77
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/l$a;->a()I

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    if-ne v1, p1, :cond_2

    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_2
    sget-object v1, Lcom/apple/android/medialibrary/results/l$a;->PLAYLISTS:Lcom/apple/android/medialibrary/results/l$a;

    .line 85
    .line 86
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/l$a;->a()I

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    if-ne v1, p1, :cond_3

    .line 91
    .line 92
    invoke-static {p0, p2, v0}, Lcom/apple/android/medialibrary/results/k;->o(Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;ZLjava/lang/String;)Lcom/apple/android/medialibrary/results/k;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    goto :goto_1

    .line 97
    :cond_3
    sget-object v1, Lcom/apple/android/medialibrary/results/l$a;->GENRES:Lcom/apple/android/medialibrary/results/l$a;

    .line 98
    .line 99
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/l$a;->a()I

    .line 100
    .line 101
    .line 102
    move-result v1

    .line 103
    if-ne v1, p1, :cond_4

    .line 104
    .line 105
    invoke-static {p0, p2, v0}, Lcom/apple/android/medialibrary/results/g;->o(Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;ZLjava/lang/String;)Lcom/apple/android/medialibrary/results/g;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    goto :goto_1

    .line 110
    :cond_4
    sget-object v1, Lcom/apple/android/medialibrary/results/l$a;->COMPOSERS:Lcom/apple/android/medialibrary/results/l$a;

    .line 111
    .line 112
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/l$a;->a()I

    .line 113
    .line 114
    .line 115
    move-result v1

    .line 116
    if-ne v1, p1, :cond_5

    .line 117
    .line 118
    invoke-static {p0, p2, v0}, Lcom/apple/android/medialibrary/results/e;->o(Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;ZLjava/lang/String;)Lcom/apple/android/medialibrary/results/e;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    goto :goto_1

    .line 123
    :cond_5
    move-object p0, v2

    .line 124
    goto :goto_1

    .line 125
    :cond_6
    :goto_0
    invoke-static {p0, p2, v0}, Lcom/apple/android/medialibrary/results/b;->o(Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;ZLjava/lang/String;)Lcom/apple/android/medialibrary/results/b;

    .line 126
    .line 127
    .line 128
    move-result-object p0

    .line 129
    :goto_1
    if-eqz p0, :cond_7

    .line 130
    .line 131
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 132
    .line 133
    .line 134
    move-result p1

    .line 135
    if-lez p1, :cond_7

    .line 136
    .line 137
    const/4 p1, 0x0

    .line 138
    invoke-virtual {p0, p1}, Lcom/apple/android/medialibrary/results/l;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 139
    .line 140
    .line 141
    move-result-object v2

    .line 142
    :cond_7
    if-eqz p0, :cond_8

    .line 143
    .line 144
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 145
    .line 146
    .line 147
    :cond_8
    return-object v2
.end method

.method public final w()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    iget-object v1, p0, LF6/g;->h:LN6/h$b;

    .line 18
    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    new-instance v1, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    const-string v2, " type of query "

    .line 24
    .line 25
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iget-object p0, p0, LF6/g;->h:LN6/h$b;

    .line 29
    .line 30
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    const-string p0, ""

    .line 43
    .line 44
    :goto_0
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    return-object p0
.end method
