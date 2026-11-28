.class public final LHb/m;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a([BLgi/c;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ltb/g;
        }
    .end annotation

    .line 1
    instance-of v0, p1, LHb/l;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LHb/l;

    .line 7
    .line 8
    iget v1, v0, LHb/l;->c:I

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
    iput v1, v0, LHb/l;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LHb/l;

    .line 21
    .line 22
    invoke-direct {v0, p1}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LHb/l;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LHb/l;->c:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    if-eq v2, v4, :cond_2

    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    iget-object p0, v0, LHb/l;->a:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast p0, Lcom/apple/android/music/storeapi/model/responses/private/FpdiSetupStatus$Companion;

    .line 42
    .line 43
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    goto/16 :goto_3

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
    iget-object p0, v0, LHb/l;->a:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast p0, [B

    .line 59
    .line 60
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    iput-object p0, v0, LHb/l;->a:Ljava/lang/Object;

    .line 72
    .line 73
    iput v4, v0, LHb/l;->c:I

    .line 74
    .line 75
    const/4 v2, 0x0

    .line 76
    const/4 v4, 0x3

    .line 77
    invoke-static {p1, v2, v0, v4}, Llb/b;->b(Llb/b;Llb/b$a;Lgi/c;I)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    if-ne p1, v1, :cond_4

    .line 82
    .line 83
    goto :goto_2

    .line 84
    :cond_4
    :goto_1
    check-cast p1, Lcom/apple/android/music/storeapi/model/Bag;

    .line 85
    .line 86
    const-string v2, "fpdi-setup"

    .line 87
    .line 88
    invoke-virtual {p1, v2}, Lcom/apple/android/music/storeapi/model/Bag;->urlFromKey(Ljava/lang/String;)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    if-nez p1, :cond_5

    .line 93
    .line 94
    const-string p1, "https://fpinit.itunes.apple.com/v1/fpdi/setup"

    .line 95
    .line 96
    :cond_5
    sget-object v2, Lcom/apple/android/music/storeapi/model/responses/private/FpdiSetupStatus;->Companion:Lcom/apple/android/music/storeapi/model/responses/private/FpdiSetupStatus$Companion;

    .line 97
    .line 98
    new-instance v4, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 99
    .line 100
    invoke-direct {v4}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;-><init>()V

    .line 101
    .line 102
    .line 103
    sget-object v5, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->POST:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 104
    .line 105
    invoke-virtual {v4, v5}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->setMethod(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 106
    .line 107
    .line 108
    move-result-object v4

    .line 109
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    invoke-virtual {v4, p1}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->setUri(Landroid/net/Uri;)Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    const-string v4, "Content-Type"

    .line 118
    .line 119
    const-string v5, "application/json"

    .line 120
    .line 121
    invoke-virtual {p1, v4, v5}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->addHeader(Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    invoke-static {p0}, Lcom/apple/android/music/storeapi/bplist/e;->b([B)[B

    .line 126
    .line 127
    .line 128
    move-result-object p0

    .line 129
    invoke-static {p0}, LGj/w;->w([B)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object p0

    .line 133
    const-string v4, "data"

    .line 134
    .line 135
    invoke-static {v4, p0}, LF9/d;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;

    .line 136
    .line 137
    .line 138
    move-result-object p0

    .line 139
    new-instance v4, Lcom/google/gson/Gson;

    .line 140
    .line 141
    invoke-direct {v4}, Lcom/google/gson/Gson;-><init>()V

    .line 142
    .line 143
    .line 144
    invoke-virtual {v4, p0}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object p0

    .line 148
    const-string v4, "toJson(...)"

    .line 149
    .line 150
    invoke-static {p0, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    sget-object v4, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 154
    .line 155
    invoke-virtual {p0, v4}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 156
    .line 157
    .line 158
    move-result-object p0

    .line 159
    const-string v4, "getBytes(...)"

    .line 160
    .line 161
    invoke-static {p0, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    invoke-virtual {p1, p0}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->setBody([B)Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 165
    .line 166
    .line 167
    move-result-object p0

    .line 168
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->build()Lcom/apple/android/music/storeapi/modelprivate/Request;

    .line 169
    .line 170
    .line 171
    move-result-object p0

    .line 172
    iput-object v2, v0, LHb/l;->a:Ljava/lang/Object;

    .line 173
    .line 174
    iput v3, v0, LHb/l;->c:I

    .line 175
    .line 176
    sget-object p1, Lsb/d;->a:Lsb/d$b;

    .line 177
    .line 178
    invoke-static {}, Lsb/d$a;->a()Lsb/c;

    .line 179
    .line 180
    .line 181
    move-result-object p1

    .line 182
    invoke-interface {p1, p0, v0}, Lsb/c;->a(Lcom/apple/android/music/storeapi/modelprivate/Request;Lgi/c;)Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    move-result-object p1

    .line 186
    if-ne p1, v1, :cond_6

    .line 187
    .line 188
    :goto_2
    return-object v1

    .line 189
    :cond_6
    move-object p0, v2

    .line 190
    :goto_3
    check-cast p1, Lcom/apple/android/music/storeapi/modelprivate/Response;

    .line 191
    .line 192
    invoke-static {p1}, LH1/n;->h(Lcom/apple/android/music/storeapi/modelprivate/Response;)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {p0, p1}, Lcom/apple/android/music/storeapi/model/responses/private/FpdiSetupStatus$Companion;->toFpdiSetupStatus(Lcom/apple/android/music/storeapi/modelprivate/Response;)Lcom/apple/android/music/storeapi/model/responses/private/FpdiSetupStatus;

    .line 196
    .line 197
    .line 198
    move-result-object p0

    .line 199
    return-object p0
.end method
