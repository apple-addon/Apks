.class public final Lwb/j$a;
.super Lxb/d$b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lwb/j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# virtual methods
.method public final a(Lcom/apple/android/music/storeapi/modelprivate/Response;)Ljava/util/List;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/storeapi/modelprivate/Response;",
            ")",
            "Ljava/util/List<",
            "Lwb/j;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 2
    .line 3
    :try_start_0
    sget-object v0, Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResultResponse;->Companion:Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResultResponse$Companion;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResultResponse$Companion;->fromResponse(Lcom/apple/android/music/storeapi/modelprivate/Response;)Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResultResponse;

    .line 6
    .line 7
    .line 8
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto/16 :goto_8

    .line 12
    .line 13
    :cond_0
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResultResponse;->getResults()Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResultResponse$Results;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_f

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResultResponse$Results;->getUser()Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResultResponse$User;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    goto/16 :goto_8

    .line 26
    .line 27
    :cond_1
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResultResponse$User;->getDsId()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    if-eqz v1, :cond_f

    .line 32
    .line 33
    invoke-static {v1}, LGj/v;->r(Ljava/lang/String;)Ljava/lang/Long;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    if-eqz v1, :cond_f

    .line 38
    .line 39
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 40
    .line 41
    .line 42
    move-result-wide v3

    .line 43
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResultResponse$User;->getAppleId()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v5

    .line 47
    if-nez v5, :cond_2

    .line 48
    .line 49
    goto/16 :goto_8

    .line 50
    .line 51
    :cond_2
    const-wide/16 v1, 0x0

    .line 52
    .line 53
    cmp-long v1, v3, v1

    .line 54
    .line 55
    if-eqz v1, :cond_f

    .line 56
    .line 57
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    if-nez v1, :cond_3

    .line 62
    .line 63
    goto/16 :goto_8

    .line 64
    .line 65
    :cond_3
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Response;->getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    :cond_4
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    const/4 v2, 0x1

    .line 78
    const/4 v6, 0x0

    .line 79
    if-eqz v1, :cond_5

    .line 80
    .line 81
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    move-object v7, v1

    .line 86
    check-cast v7, Lkotlin/Pair;

    .line 87
    .line 88
    invoke-virtual {v7}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v7

    .line 92
    check-cast v7, Ljava/lang/String;

    .line 93
    .line 94
    const-string v8, "X-Set-Apple-Store-Front"

    .line 95
    .line 96
    invoke-static {v7, v8, v2}, LGj/w;->y(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 97
    .line 98
    .line 99
    move-result v7

    .line 100
    if-eqz v7, :cond_4

    .line 101
    .line 102
    goto :goto_0

    .line 103
    :cond_5
    move-object v1, v6

    .line 104
    :goto_0
    check-cast v1, Lkotlin/Pair;

    .line 105
    .line 106
    if-eqz v1, :cond_6

    .line 107
    .line 108
    invoke-virtual {v1}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    goto :goto_1

    .line 113
    :cond_6
    move-object p0, v6

    .line 114
    :goto_1
    instance-of v1, p0, Ljava/lang/String;

    .line 115
    .line 116
    if-eqz v1, :cond_7

    .line 117
    .line 118
    check-cast p0, Ljava/lang/String;

    .line 119
    .line 120
    goto :goto_2

    .line 121
    :cond_7
    move-object p0, v6

    .line 122
    :goto_2
    if-nez p0, :cond_c

    .line 123
    .line 124
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Response;->getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 125
    .line 126
    .line 127
    move-result-object p0

    .line 128
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 129
    .line 130
    .line 131
    move-result-object p0

    .line 132
    :cond_8
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 133
    .line 134
    .line 135
    move-result p1

    .line 136
    if-eqz p1, :cond_9

    .line 137
    .line 138
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object p1

    .line 142
    move-object v1, p1

    .line 143
    check-cast v1, Lkotlin/Pair;

    .line 144
    .line 145
    invoke-virtual {v1}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    check-cast v1, Ljava/lang/String;

    .line 150
    .line 151
    const-string v7, "X-Apple-Request-Store-Front"

    .line 152
    .line 153
    invoke-static {v1, v7, v2}, LGj/w;->y(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 154
    .line 155
    .line 156
    move-result v1

    .line 157
    if-eqz v1, :cond_8

    .line 158
    .line 159
    goto :goto_3

    .line 160
    :cond_9
    move-object p1, v6

    .line 161
    :goto_3
    check-cast p1, Lkotlin/Pair;

    .line 162
    .line 163
    if-eqz p1, :cond_a

    .line 164
    .line 165
    invoke-virtual {p1}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object p0

    .line 169
    goto :goto_4

    .line 170
    :cond_a
    move-object p0, v6

    .line 171
    :goto_4
    instance-of p1, p0, Ljava/lang/String;

    .line 172
    .line 173
    if-eqz p1, :cond_b

    .line 174
    .line 175
    move-object v6, p0

    .line 176
    check-cast v6, Ljava/lang/String;

    .line 177
    .line 178
    :cond_b
    move-object v8, v6

    .line 179
    goto :goto_5

    .line 180
    :cond_c
    move-object v8, p0

    .line 181
    :goto_5
    new-instance v2, Lwb/j;

    .line 182
    .line 183
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResultResponse$User;->getFirstName()Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object p0

    .line 187
    const-string p1, ""

    .line 188
    .line 189
    if-nez p0, :cond_d

    .line 190
    .line 191
    move-object v6, p1

    .line 192
    goto :goto_6

    .line 193
    :cond_d
    move-object v6, p0

    .line 194
    :goto_6
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResultResponse$User;->getLastName()Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object p0

    .line 198
    if-nez p0, :cond_e

    .line 199
    .line 200
    move-object v7, p1

    .line 201
    goto :goto_7

    .line 202
    :cond_e
    move-object v7, p0

    .line 203
    :goto_7
    invoke-direct/range {v2 .. v8}, Lwb/j;-><init>(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 204
    .line 205
    .line 206
    invoke-static {v2}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 207
    .line 208
    .line 209
    move-result-object p0

    .line 210
    :catch_0
    :cond_f
    :goto_8
    return-object p0
.end method
