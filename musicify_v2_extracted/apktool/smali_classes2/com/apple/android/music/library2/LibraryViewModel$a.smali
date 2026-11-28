.class public final Lcom/apple/android/music/library2/LibraryViewModel$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/library2/LibraryViewModel;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# virtual methods
.method public final a(Ljava/util/List;Lgi/c;)Ljava/lang/Object;
    .locals 11

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/library2/W;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/android/music/library2/W;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/library2/W;->f:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/library2/W;->f:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/library2/W;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/library2/W;-><init>(Lcom/apple/android/music/library2/LibraryViewModel$a;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Lcom/apple/android/music/library2/W;->d:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Lcom/apple/android/music/library2/W;->f:I

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    const/4 v3, 0x0

    .line 33
    if-eqz v1, :cond_2

    .line 34
    .line 35
    if-ne v1, v2, :cond_1

    .line 36
    .line 37
    iget p1, v0, Lcom/apple/android/music/library2/W;->a:I

    .line 38
    .line 39
    iget-object v1, v0, Lcom/apple/android/music/library2/W;->c:Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 40
    .line 41
    iget-object v4, v0, Lcom/apple/android/music/library2/W;->b:Ljava/util/Iterator;

    .line 42
    .line 43
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    goto/16 :goto_5

    .line 47
    .line 48
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 49
    .line 50
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 51
    .line 52
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p0

    .line 56
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    invoke-static {}, Lcom/apple/android/music/library2/LibraryViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    if-eqz p0, :cond_b

    .line 67
    .line 68
    check-cast p0, Lcom/apple/android/medialibrary/library/a;

    .line 69
    .line 70
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 71
    .line 72
    .line 73
    move-result p0

    .line 74
    if-ne p0, v2, :cond_b

    .line 75
    .line 76
    check-cast p1, Ljava/lang/Iterable;

    .line 77
    .line 78
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    move-object v4, p0

    .line 83
    move p0, v3

    .line 84
    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 85
    .line 86
    .line 87
    move-result p1

    .line 88
    if-eqz p1, :cond_a

    .line 89
    .line 90
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    add-int/lit8 v1, p0, 0x1

    .line 95
    .line 96
    const/4 v5, 0x0

    .line 97
    if-ltz p0, :cond_9

    .line 98
    .line 99
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 100
    .line 101
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    instance-of v6, p0, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 106
    .line 107
    if-eqz v6, :cond_3

    .line 108
    .line 109
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 110
    .line 111
    goto :goto_2

    .line 112
    :cond_3
    move-object p0, v5

    .line 113
    :goto_2
    if-eqz p0, :cond_8

    .line 114
    .line 115
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->isSmart()Z

    .line 116
    .line 117
    .line 118
    move-result p0

    .line 119
    if-ne p0, v2, :cond_8

    .line 120
    .line 121
    sget-object p0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeContainer:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 122
    .line 123
    sget-object v6, LM6/d$b;->ID_TYPE_PID:LM6/d$b;

    .line 124
    .line 125
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 126
    .line 127
    .line 128
    move-result-object v7

    .line 129
    if-eqz v7, :cond_4

    .line 130
    .line 131
    invoke-virtual {v7}, Ljava/lang/Long;->longValue()J

    .line 132
    .line 133
    .line 134
    move-result-wide v7

    .line 135
    goto :goto_3

    .line 136
    :cond_4
    const-wide/16 v7, 0x0

    .line 137
    .line 138
    :goto_3
    new-instance v9, LM6/d;

    .line 139
    .line 140
    invoke-direct {v9, p0, v6, v7, v8}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 141
    .line 142
    .line 143
    new-instance p0, LN6/f$a;

    .line 144
    .line 145
    invoke-direct {p0}, LN6/f$a;-><init>()V

    .line 146
    .line 147
    .line 148
    iput-boolean v3, p0, LN6/h$a;->f:Z

    .line 149
    .line 150
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 151
    .line 152
    .line 153
    move-result-object p1

    .line 154
    instance-of v6, p1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 155
    .line 156
    if-eqz v6, :cond_5

    .line 157
    .line 158
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 159
    .line 160
    goto :goto_4

    .line 161
    :cond_5
    move-object p1, v5

    .line 162
    :goto_4
    if-eqz p1, :cond_8

    .line 163
    .line 164
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 165
    .line 166
    .line 167
    move-result-object v5

    .line 168
    if-eqz v5, :cond_7

    .line 169
    .line 170
    new-instance v6, LN6/f;

    .line 171
    .line 172
    invoke-direct {v6, p0}, LN6/f;-><init>(LN6/f$a;)V

    .line 173
    .line 174
    .line 175
    check-cast v5, Lcom/apple/android/medialibrary/library/a;

    .line 176
    .line 177
    invoke-virtual {v5, v9, v6}, Lcom/apple/android/medialibrary/library/a;->e(LM6/d;LN6/g;)Lzh/m;

    .line 178
    .line 179
    .line 180
    move-result-object p0

    .line 181
    iput-object v4, v0, Lcom/apple/android/music/library2/W;->b:Ljava/util/Iterator;

    .line 182
    .line 183
    iput-object p1, v0, Lcom/apple/android/music/library2/W;->c:Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 184
    .line 185
    iput v1, v0, Lcom/apple/android/music/library2/W;->a:I

    .line 186
    .line 187
    iput v2, v0, Lcom/apple/android/music/library2/W;->f:I

    .line 188
    .line 189
    invoke-static {p0, v0}, Lcom/apple/android/music/utils/P0;->a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object p0

    .line 193
    if-ne p0, p2, :cond_6

    .line 194
    .line 195
    return-object p2

    .line 196
    :cond_6
    move v10, v1

    .line 197
    move-object v1, p1

    .line 198
    move p1, v10

    .line 199
    :goto_5
    check-cast p0, Lcom/apple/android/medialibrary/results/l;

    .line 200
    .line 201
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 202
    .line 203
    .line 204
    move-result p0

    .line 205
    move-object v10, v1

    .line 206
    move v1, p1

    .line 207
    move-object p1, v10

    .line 208
    goto :goto_6

    .line 209
    :cond_7
    move p0, v3

    .line 210
    :goto_6
    invoke-virtual {p1, p0}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->setItemCount(I)V

    .line 211
    .line 212
    .line 213
    :cond_8
    move p0, v1

    .line 214
    goto/16 :goto_1

    .line 215
    .line 216
    :cond_9
    invoke-static {}, Lbi/o;->z()V

    .line 217
    .line 218
    .line 219
    throw v5

    .line 220
    :cond_a
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 221
    .line 222
    return-object p0

    .line 223
    :cond_b
    invoke-static {}, Lcom/apple/android/music/library2/LibraryViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 227
    .line 228
    return-object p0
.end method
