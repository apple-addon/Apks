.class public final Lcom/apple/android/medialibrary/results/n;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public a:Ljava/lang/String;

.field public b:Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNativeVector;


# virtual methods
.method public final a(I)Lcom/apple/android/medialibrary/results/l;
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/apple/android/medialibrary/results/n;->b:Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNativeVector;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_9

    .line 5
    .line 6
    int-to-long v2, p1

    .line 7
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNativeVector;->size()J

    .line 8
    .line 9
    .line 10
    move-result-wide v4

    .line 11
    cmp-long p1, v2, v4

    .line 12
    .line 13
    if-gez p1, :cond_9

    .line 14
    .line 15
    iget-object p0, p0, Lcom/apple/android/medialibrary/results/n;->b:Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNativeVector;

    .line 16
    .line 17
    invoke-virtual {p0, v2, v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNativeVector;->get(J)Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;->resultsType()I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    sget-object v0, Lcom/apple/android/medialibrary/results/l$a;->ITEMS:Lcom/apple/android/medialibrary/results/l$a;

    .line 30
    .line 31
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/l$a;->a()I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    const-string v2, "n"

    .line 36
    .line 37
    const/4 v3, 0x0

    .line 38
    if-eq p1, v0, :cond_8

    .line 39
    .line 40
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;->resultsType()I

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    sget-object v0, Lcom/apple/android/medialibrary/results/l$a;->PLAYLIST_ITEMS:Lcom/apple/android/medialibrary/results/l$a;

    .line 49
    .line 50
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/l$a;->a()I

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    if-ne p1, v0, :cond_0

    .line 55
    .line 56
    goto/16 :goto_1

    .line 57
    .line 58
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;->resultsType()I

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    sget-object v0, Lcom/apple/android/medialibrary/results/l$a;->ALBUMS:Lcom/apple/android/medialibrary/results/l$a;

    .line 67
    .line 68
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/l$a;->a()I

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    if-ne p1, v0, :cond_1

    .line 73
    .line 74
    invoke-static {p0, v3, v2}, Lcom/apple/android/medialibrary/results/a;->o(Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;ZLjava/lang/String;)Lcom/apple/android/medialibrary/results/a;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    return-object p0

    .line 79
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;->resultsType()I

    .line 84
    .line 85
    .line 86
    move-result p1

    .line 87
    sget-object v0, Lcom/apple/android/medialibrary/results/l$a;->ARTISTS:Lcom/apple/android/medialibrary/results/l$a;

    .line 88
    .line 89
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/l$a;->a()I

    .line 90
    .line 91
    .line 92
    move-result v0

    .line 93
    if-ne p1, v0, :cond_2

    .line 94
    .line 95
    invoke-static {p0, v3, v2}, Lcom/apple/android/medialibrary/results/b;->o(Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;ZLjava/lang/String;)Lcom/apple/android/medialibrary/results/b;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    return-object p0

    .line 100
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;->resultsType()I

    .line 105
    .line 106
    .line 107
    move-result p1

    .line 108
    sget-object v0, Lcom/apple/android/medialibrary/results/l$a;->PLAYLISTS:Lcom/apple/android/medialibrary/results/l$a;

    .line 109
    .line 110
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/l$a;->a()I

    .line 111
    .line 112
    .line 113
    move-result v0

    .line 114
    if-ne p1, v0, :cond_3

    .line 115
    .line 116
    invoke-static {p0, v3, v2}, Lcom/apple/android/medialibrary/results/k;->o(Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;ZLjava/lang/String;)Lcom/apple/android/medialibrary/results/k;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    return-object p0

    .line 121
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;->resultsType()I

    .line 126
    .line 127
    .line 128
    move-result p1

    .line 129
    sget-object v0, Lcom/apple/android/medialibrary/results/l$a;->GENRES:Lcom/apple/android/medialibrary/results/l$a;

    .line 130
    .line 131
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/l$a;->a()I

    .line 132
    .line 133
    .line 134
    move-result v0

    .line 135
    if-ne p1, v0, :cond_4

    .line 136
    .line 137
    invoke-static {p0, v3, v2}, Lcom/apple/android/medialibrary/results/g;->o(Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;ZLjava/lang/String;)Lcom/apple/android/medialibrary/results/g;

    .line 138
    .line 139
    .line 140
    move-result-object p0

    .line 141
    return-object p0

    .line 142
    :cond_4
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;->resultsType()I

    .line 147
    .line 148
    .line 149
    move-result p1

    .line 150
    sget-object v0, Lcom/apple/android/medialibrary/results/l$a;->COMPOSERS:Lcom/apple/android/medialibrary/results/l$a;

    .line 151
    .line 152
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/l$a;->a()I

    .line 153
    .line 154
    .line 155
    move-result v0

    .line 156
    if-ne p1, v0, :cond_5

    .line 157
    .line 158
    invoke-static {p0, v3, v2}, Lcom/apple/android/medialibrary/results/e;->o(Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;ZLjava/lang/String;)Lcom/apple/android/medialibrary/results/e;

    .line 159
    .line 160
    .line 161
    move-result-object p0

    .line 162
    return-object p0

    .line 163
    :cond_5
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;

    .line 164
    .line 165
    .line 166
    move-result-object p1

    .line 167
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;->resultsType()I

    .line 168
    .line 169
    .line 170
    move-result p1

    .line 171
    sget-object v0, Lcom/apple/android/medialibrary/results/l$a;->COLLECTION:Lcom/apple/android/medialibrary/results/l$a;

    .line 172
    .line 173
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/l$a;->a()I

    .line 174
    .line 175
    .line 176
    move-result v0

    .line 177
    if-eq p1, v0, :cond_7

    .line 178
    .line 179
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;

    .line 180
    .line 181
    .line 182
    move-result-object p1

    .line 183
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;->resultsType()I

    .line 184
    .line 185
    .line 186
    move-result p1

    .line 187
    sget-object v0, Lcom/apple/android/medialibrary/results/l$a;->ENTITIES:Lcom/apple/android/medialibrary/results/l$a;

    .line 188
    .line 189
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/l$a;->a()I

    .line 190
    .line 191
    .line 192
    move-result v0

    .line 193
    if-ne p1, v0, :cond_6

    .line 194
    .line 195
    goto :goto_0

    .line 196
    :cond_6
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;

    .line 197
    .line 198
    .line 199
    move-result-object p0

    .line 200
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;->resultsType()I

    .line 201
    .line 202
    .line 203
    return-object v1

    .line 204
    :cond_7
    :goto_0
    invoke-static {p0, v3, v2}, Lcom/apple/android/medialibrary/results/f;->o(Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;ZLjava/lang/String;)Lcom/apple/android/medialibrary/results/f;

    .line 205
    .line 206
    .line 207
    move-result-object p0

    .line 208
    return-object p0

    .line 209
    :cond_8
    :goto_1
    invoke-static {p0, v3, v2}, Lcom/apple/android/medialibrary/results/i;->o(Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;ZLjava/lang/String;)Lcom/apple/android/medialibrary/results/i;

    .line 210
    .line 211
    .line 212
    move-result-object p0

    .line 213
    return-object p0

    .line 214
    :cond_9
    return-object v1
.end method
