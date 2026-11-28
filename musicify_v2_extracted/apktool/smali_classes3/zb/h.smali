.class public final Lzb/h;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Llb/b;Ljava/lang/String;[BLjava/util/Map;Lgi/c;)Ljava/io/Serializable;
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ltb/g;,
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    instance-of v0, p4, Lzb/g;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p4

    .line 6
    check-cast v0, Lzb/g;

    .line 7
    .line 8
    iget v1, v0, Lzb/g;->b:I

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
    iput v1, v0, Lzb/g;->b:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lzb/g;

    .line 21
    .line 22
    invoke-direct {v0, p4}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p4, v0, Lzb/g;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lzb/g;->b:I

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
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto/16 :goto_3

    .line 40
    .line 41
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 42
    .line 43
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 44
    .line 45
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    throw p0

    .line 49
    :cond_2
    invoke-static {p4}, LG4/f;->b(Ljava/lang/Object;)Ltb/c$a;

    .line 50
    .line 51
    .line 52
    move-result-object p4

    .line 53
    sget-object v2, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->POST:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 54
    .line 55
    invoke-virtual {p4, v2}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p4, p1}, Ltb/c$a;->f(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    invoke-static {}, Lla/f0;->z()LP8/a;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-virtual {p1}, LP8/a;->a()Lcom/apple/android/music/foothill/impl/d;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    invoke-virtual {p1}, Lcom/apple/android/music/foothill/impl/d;->a()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    const-string v2, "X-Guid"

    .line 74
    .line 75
    invoke-virtual {p4, v2, p1}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    const-string p1, "Content-Type"

    .line 79
    .line 80
    const-string v2, "application/json"

    .line 81
    .line 82
    invoke-virtual {p4, p1, v2}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    const-string p1, "<this>"

    .line 86
    .line 87
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {p0}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    invoke-interface {p1}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->dsid()J

    .line 95
    .line 96
    .line 97
    move-result-wide v4

    .line 98
    invoke-virtual {p0}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    invoke-interface {p0}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->signedOutDsid()Ljava/lang/Long;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    const-wide/16 v6, 0x0

    .line 107
    .line 108
    if-eqz p0, :cond_3

    .line 109
    .line 110
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 111
    .line 112
    .line 113
    move-result-wide p0

    .line 114
    goto :goto_1

    .line 115
    :cond_3
    move-wide p0, v6

    .line 116
    :goto_1
    cmp-long v2, v4, v6

    .line 117
    .line 118
    if-lez v2, :cond_4

    .line 119
    .line 120
    goto :goto_2

    .line 121
    :cond_4
    move-wide v4, p0

    .line 122
    :goto_2
    invoke-static {v4, v5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    const-string p1, "X-Secure-Invalidation-Dsid"

    .line 127
    .line 128
    invoke-virtual {p4, p1, p0}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {p4, p3}, Ltb/c$a;->d(Ljava/util/Map;)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {p4, p2}, Ltb/c$a;->b([B)V

    .line 135
    .line 136
    .line 137
    iput-boolean v3, p4, Ltb/c$a;->e:Z

    .line 138
    .line 139
    new-instance v4, Ltb/g;

    .line 140
    .line 141
    const/4 v7, 0x0

    .line 142
    const/4 v8, 0x0

    .line 143
    const/16 v5, 0x193

    .line 144
    .line 145
    const/4 v6, 0x0

    .line 146
    const/16 v9, 0xe

    .line 147
    .line 148
    invoke-direct/range {v4 .. v9}, Ltb/g;-><init>(ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;I)V

    .line 149
    .line 150
    .line 151
    iput-object v4, p4, Ltb/c$a;->g:Ltb/g;

    .line 152
    .line 153
    invoke-virtual {p4}, Ltb/c$a;->a()Ltb/b;

    .line 154
    .line 155
    .line 156
    move-result-object p0

    .line 157
    iput v3, v0, Lzb/g;->b:I

    .line 158
    .line 159
    invoke-static {p0, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object p4

    .line 163
    if-ne p4, v1, :cond_5

    .line 164
    .line 165
    return-object v1

    .line 166
    :cond_5
    :goto_3
    check-cast p4, Ltb/f;

    .line 167
    .line 168
    invoke-static {p4}, LH1/n;->i(Ltb/f;)V

    .line 169
    .line 170
    .line 171
    iget-object p0, p4, Ltb/f;->b:Lcom/apple/android/music/storeapi/modelprivate/Response;

    .line 172
    .line 173
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/modelprivate/Response;->getBody()[B

    .line 174
    .line 175
    .line 176
    move-result-object p0

    .line 177
    return-object p0
.end method
