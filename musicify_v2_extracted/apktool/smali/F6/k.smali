.class public final LF6/k;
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

.field public g:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LM6/d;",
            ">;"
        }
    .end annotation
.end field

.field public h:LN6/g;


# virtual methods
.method public final t(Lzh/o;)V
    .locals 5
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
    iget-object v0, p0, LF6/k;->g:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    new-instance v2, Lcom/apple/android/medialibrary/javanative/medialibrary/query/ItemInfoVector$ItemInfoVectorNative;

    .line 8
    .line 9
    invoke-direct {v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/ItemInfoVector$ItemInfoVectorNative;-><init>()V

    .line 10
    .line 11
    .line 12
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    if-eqz v3, :cond_1

    .line 17
    .line 18
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    check-cast v3, LM6/d;

    .line 23
    .line 24
    if-eqz v3, :cond_0

    .line 25
    .line 26
    invoke-virtual {v3}, LM6/d;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    iget-object v3, v3, LM6/d;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;

    .line 30
    .line 31
    invoke-virtual {v2, v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/ItemInfoVector$ItemInfoVectorNative;->pushBack(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    iget-object v1, p0, LF6/k;->f:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 36
    .line 37
    iget-object v3, p0, LF6/k;->h:LN6/g;

    .line 38
    .line 39
    if-eqz v3, :cond_2

    .line 40
    .line 41
    invoke-interface {v3}, LN6/g;->a()Z

    .line 42
    .line 43
    .line 44
    move-result v4

    .line 45
    invoke-interface {v3}, LN6/g;->i()Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;->queryEntitiesMetadata(Lcom/apple/android/medialibrary/javanative/medialibrary/query/ItemInfoVector$ItemInfoVectorNative;Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;)Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-virtual {v3}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 58
    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_2
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;->queryEntitiesMetadata(Lcom/apple/android/medialibrary/javanative/medialibrary/query/ItemInfoVector$ItemInfoVectorNative;)Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    const/4 v4, 0x0

    .line 70
    :goto_1
    invoke-virtual {v2}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 71
    .line 72
    .line 73
    if-eqz v1, :cond_a

    .line 74
    .line 75
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    if-nez v2, :cond_3

    .line 80
    .line 81
    goto/16 :goto_3

    .line 82
    .line 83
    :cond_3
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;->resultsType()I

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    new-instance v2, Ljava/lang/StringBuilder;

    .line 92
    .line 93
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 94
    .line 95
    .line 96
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 97
    .line 98
    .line 99
    move-result-object v3

    .line 100
    invoke-virtual {v3}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v3

    .line 104
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    const-string v3, " QueryEntityMetadata"

    .line 108
    .line 109
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v2

    .line 116
    sget-object v3, Lcom/apple/android/medialibrary/results/l$a;->ITEMS:Lcom/apple/android/medialibrary/results/l$a;

    .line 117
    .line 118
    invoke-virtual {v3}, Lcom/apple/android/medialibrary/results/l$a;->a()I

    .line 119
    .line 120
    .line 121
    move-result v3

    .line 122
    if-ne v3, v0, :cond_4

    .line 123
    .line 124
    invoke-static {v1, v4, v2}, Lcom/apple/android/medialibrary/results/i;->o(Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;ZLjava/lang/String;)Lcom/apple/android/medialibrary/results/i;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    goto :goto_2

    .line 129
    :cond_4
    sget-object v3, Lcom/apple/android/medialibrary/results/l$a;->ALBUMS:Lcom/apple/android/medialibrary/results/l$a;

    .line 130
    .line 131
    invoke-virtual {v3}, Lcom/apple/android/medialibrary/results/l$a;->a()I

    .line 132
    .line 133
    .line 134
    move-result v3

    .line 135
    if-ne v3, v0, :cond_5

    .line 136
    .line 137
    invoke-static {v1, v4, v2}, Lcom/apple/android/medialibrary/results/a;->o(Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;ZLjava/lang/String;)Lcom/apple/android/medialibrary/results/a;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    goto :goto_2

    .line 142
    :cond_5
    sget-object v3, Lcom/apple/android/medialibrary/results/l$a;->ARTISTS:Lcom/apple/android/medialibrary/results/l$a;

    .line 143
    .line 144
    invoke-virtual {v3}, Lcom/apple/android/medialibrary/results/l$a;->a()I

    .line 145
    .line 146
    .line 147
    move-result v3

    .line 148
    if-ne v3, v0, :cond_6

    .line 149
    .line 150
    invoke-static {v1, v4, v2}, Lcom/apple/android/medialibrary/results/b;->o(Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;ZLjava/lang/String;)Lcom/apple/android/medialibrary/results/b;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    goto :goto_2

    .line 155
    :cond_6
    sget-object v3, Lcom/apple/android/medialibrary/results/l$a;->PLAYLISTS:Lcom/apple/android/medialibrary/results/l$a;

    .line 156
    .line 157
    invoke-virtual {v3}, Lcom/apple/android/medialibrary/results/l$a;->a()I

    .line 158
    .line 159
    .line 160
    move-result v3

    .line 161
    if-ne v3, v0, :cond_7

    .line 162
    .line 163
    invoke-static {v1, v4, v2}, Lcom/apple/android/medialibrary/results/k;->o(Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;ZLjava/lang/String;)Lcom/apple/android/medialibrary/results/k;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    goto :goto_2

    .line 168
    :cond_7
    sget-object v3, Lcom/apple/android/medialibrary/results/l$a;->GENRES:Lcom/apple/android/medialibrary/results/l$a;

    .line 169
    .line 170
    invoke-virtual {v3}, Lcom/apple/android/medialibrary/results/l$a;->a()I

    .line 171
    .line 172
    .line 173
    move-result v3

    .line 174
    if-ne v3, v0, :cond_8

    .line 175
    .line 176
    invoke-static {v1, v4, v2}, Lcom/apple/android/medialibrary/results/g;->o(Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;ZLjava/lang/String;)Lcom/apple/android/medialibrary/results/g;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    goto :goto_2

    .line 181
    :cond_8
    sget-object v3, Lcom/apple/android/medialibrary/results/l$a;->COMPOSERS:Lcom/apple/android/medialibrary/results/l$a;

    .line 182
    .line 183
    invoke-virtual {v3}, Lcom/apple/android/medialibrary/results/l$a;->a()I

    .line 184
    .line 185
    .line 186
    move-result v3

    .line 187
    if-ne v3, v0, :cond_9

    .line 188
    .line 189
    invoke-static {v1, v4, v2}, Lcom/apple/android/medialibrary/results/e;->o(Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;ZLjava/lang/String;)Lcom/apple/android/medialibrary/results/e;

    .line 190
    .line 191
    .line 192
    move-result-object v0

    .line 193
    goto :goto_2

    .line 194
    :cond_9
    const/4 v0, 0x0

    .line 195
    :goto_2
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    new-instance v1, LF6/f;

    .line 199
    .line 200
    const/4 v2, 0x0

    .line 201
    invoke-direct {v1, v0, v2}, LF6/f;-><init>(Ljava/lang/Object;I)V

    .line 202
    .line 203
    .line 204
    invoke-virtual {p0, p1, v0, v1}, LD6/a;->r(Lzh/o;Ljava/lang/Object;Ljava/lang/Runnable;)V

    .line 205
    .line 206
    .line 207
    return-void

    .line 208
    :cond_a
    :goto_3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 209
    .line 210
    .line 211
    iget-object p0, p0, LF6/n;->d:LAh/b;

    .line 212
    .line 213
    if-eqz p0, :cond_b

    .line 214
    .line 215
    invoke-interface {p0}, LAh/b;->e()Z

    .line 216
    .line 217
    .line 218
    move-result p0

    .line 219
    if-nez p0, :cond_b

    .line 220
    .line 221
    new-instance p0, LA6/b;

    .line 222
    .line 223
    const-string v0, "native query returned null result"

    .line 224
    .line 225
    invoke-direct {p0, v0}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 226
    .line 227
    .line 228
    invoke-interface {p1, p0}, Lzh/o;->onError(Ljava/lang/Throwable;)V

    .line 229
    .line 230
    .line 231
    :cond_b
    return-void
.end method
