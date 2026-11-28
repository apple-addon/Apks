.class public final LIb/b;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a([BLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    instance-of v0, p1, LIb/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LIb/a;

    .line 7
    .line 8
    iget v1, v0, LIb/a;->c:I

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
    iput v1, v0, LIb/a;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LIb/a;

    .line 21
    .line 22
    invoke-direct {v0, p1}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LIb/a;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LIb/a;->c:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p0, v0, LIb/a;->a:Lcom/apple/android/music/storeapi/model/responses/radio/RadioFetchMetadataResponse$Companion;

    .line 37
    .line 38
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto/16 :goto_1

    .line 42
    .line 43
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 44
    .line 45
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 46
    .line 47
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw p0

    .line 51
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    new-instance p1, Lkotlin/Pair;

    .line 55
    .line 56
    const-string v2, "timed-metadata"

    .line 57
    .line 58
    invoke-direct {p1, v2, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    invoke-static {p1}, Lbi/G;->o(Lkotlin/Pair;)Ljava/util/Map;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    new-instance p1, Lkotlin/Pair;

    .line 66
    .line 67
    const-string v2, "content"

    .line 68
    .line 69
    invoke-direct {p1, v2, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    const/4 p0, 0x3

    .line 73
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    new-instance v2, Lkotlin/Pair;

    .line 78
    .line 79
    const-string v4, "version"

    .line 80
    .line 81
    invoke-direct {v2, v4, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    filled-new-array {p1, v2}, [Lkotlin/Pair;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    invoke-static {p0}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    new-instance p1, Lcom/apple/android/music/storeapi/bplist/a;

    .line 93
    .line 94
    invoke-direct {p1}, Lcom/apple/android/music/storeapi/bplist/a;-><init>()V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p1, p0}, Lcom/apple/android/music/storeapi/bplist/a;->a(Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    invoke-static {p1}, Lcom/apple/android/music/storeapi/bplist/c;->h(Lcom/apple/android/music/storeapi/bplist/a;)[B

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    const-string p1, "serialize(...)"

    .line 105
    .line 106
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    invoke-virtual {p1}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    invoke-interface {p1}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->dsid()J

    .line 118
    .line 119
    .line 120
    move-result-wide v4

    .line 121
    invoke-static {v4, v5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    sget-object v2, Lcom/apple/android/music/storeapi/model/responses/radio/RadioFetchMetadataResponse;->Companion:Lcom/apple/android/music/storeapi/model/responses/radio/RadioFetchMetadataResponse$Companion;

    .line 126
    .line 127
    new-instance v4, Ltb/c$a;

    .line 128
    .line 129
    invoke-direct {v4}, Ltb/c$a;-><init>()V

    .line 130
    .line 131
    .line 132
    sget-object v5, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->POST:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 133
    .line 134
    invoke-virtual {v4, v5}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 135
    .line 136
    .line 137
    const-string v5, "radio/fetchMetadata-url"

    .line 138
    .line 139
    iput-object v5, v4, Ltb/c$a;->a:Ljava/lang/String;

    .line 140
    .line 141
    const-string v5, "Content-Type"

    .line 142
    .line 143
    const-string v6, "application/x-apple-plist"

    .line 144
    .line 145
    invoke-virtual {v4, v5, v6}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    const-string v5, "X-Dsid"

    .line 149
    .line 150
    invoke-virtual {v4, v5, p1}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    invoke-static {}, Lla/f0;->z()LP8/a;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    invoke-virtual {p1}, LP8/a;->a()Lcom/apple/android/music/foothill/impl/d;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    invoke-virtual {p1}, Lcom/apple/android/music/foothill/impl/d;->a()Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    const-string v5, "X-Guid"

    .line 166
    .line 167
    invoke-virtual {v4, v5, p1}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {v4, p0}, Ltb/c$a;->b([B)V

    .line 171
    .line 172
    .line 173
    invoke-virtual {v4}, Ltb/c$a;->a()Ltb/b;

    .line 174
    .line 175
    .line 176
    move-result-object p0

    .line 177
    iput-object v2, v0, LIb/a;->a:Lcom/apple/android/music/storeapi/model/responses/radio/RadioFetchMetadataResponse$Companion;

    .line 178
    .line 179
    iput v3, v0, LIb/a;->c:I

    .line 180
    .line 181
    invoke-static {p0, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    move-result-object p1

    .line 185
    if-ne p1, v1, :cond_3

    .line 186
    .line 187
    return-object v1

    .line 188
    :cond_3
    move-object p0, v2

    .line 189
    :goto_1
    check-cast p1, Ltb/f;

    .line 190
    .line 191
    invoke-static {p1}, LH1/n;->i(Ltb/f;)V

    .line 192
    .line 193
    .line 194
    invoke-virtual {p0, p1}, Lcom/apple/android/music/storeapi/model/responses/radio/RadioFetchMetadataResponse$Companion;->toRadioFetchMetadataResponse(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/radio/RadioFetchMetadataResponse;

    .line 195
    .line 196
    .line 197
    move-result-object p0

    .line 198
    return-object p0
.end method
