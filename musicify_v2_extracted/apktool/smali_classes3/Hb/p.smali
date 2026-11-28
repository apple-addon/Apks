.class public final LHb/p;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lwb/f;[BLgi/c;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ltb/g;
        }
    .end annotation

    .line 1
    instance-of v0, p2, LHb/o;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LHb/o;

    .line 7
    .line 8
    iget v1, v0, LHb/o;->c:I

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
    iput v1, v0, LHb/o;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LHb/o;

    .line 21
    .line 22
    invoke-direct {v0, p2}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, LHb/o;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LHb/o;->c:I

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
    iget-object p0, v0, LHb/o;->a:Lcom/apple/android/music/storeapi/model/responses/MachineDataProvisioningStatus$Companion;

    .line 37
    .line 38
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto/16 :goto_5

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
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    sget-object p2, Lwb/f;->V1:Lwb/f;

    .line 55
    .line 56
    if-ne p0, p2, :cond_3

    .line 57
    .line 58
    const-string v2, "md-finish-provisioning"

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_3
    const-string v2, "amd-finish-provisioning"

    .line 62
    .line 63
    :goto_1
    sget-object v4, Lcom/apple/android/music/storeapi/model/responses/MachineDataProvisioningStatus;->Companion:Lcom/apple/android/music/storeapi/model/responses/MachineDataProvisioningStatus$Companion;

    .line 64
    .line 65
    new-instance v5, Ltb/c$a;

    .line 66
    .line 67
    invoke-direct {v5}, Ltb/c$a;-><init>()V

    .line 68
    .line 69
    .line 70
    sget-object v6, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->POST:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 71
    .line 72
    invoke-virtual {v5, v6}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 73
    .line 74
    .line 75
    iput-object v2, v5, Ltb/c$a;->a:Ljava/lang/String;

    .line 76
    .line 77
    const/4 v2, 0x0

    .line 78
    iput-boolean v2, v5, Ltb/c$a;->d:Z

    .line 79
    .line 80
    new-instance v2, LHb/n;

    .line 81
    .line 82
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 83
    .line 84
    .line 85
    iput-object v2, v5, Ltb/c$a;->h:Loi/q;

    .line 86
    .line 87
    const-string v2, "Content-Type"

    .line 88
    .line 89
    const-string v6, "application/x-apple-plist"

    .line 90
    .line 91
    invoke-virtual {v5, v2, v6}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    if-ne p0, p2, :cond_4

    .line 95
    .line 96
    invoke-static {}, LJ3/F;->b()J

    .line 97
    .line 98
    .line 99
    move-result-wide v6

    .line 100
    goto :goto_2

    .line 101
    :cond_4
    sget-object v2, Lwb/f;->V3:Lwb/f;

    .line 102
    .line 103
    if-ne p0, v2, :cond_5

    .line 104
    .line 105
    sget-object v2, Lcom/apple/android/music/foothill/javanative/ADIInterface;->a:Lcom/apple/android/music/foothill/javanative/ADIInterface$Companion;

    .line 106
    .line 107
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 108
    .line 109
    .line 110
    sget-wide v6, Lcom/apple/android/music/foothill/javanative/ADIInterface;->g:J

    .line 111
    .line 112
    goto :goto_2

    .line 113
    :cond_5
    sget-object v2, Lcom/apple/android/music/foothill/javanative/ADIInterface;->a:Lcom/apple/android/music/foothill/javanative/ADIInterface$Companion;

    .line 114
    .line 115
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 116
    .line 117
    .line 118
    sget-wide v6, Lcom/apple/android/music/foothill/javanative/ADIInterface;->f:J

    .line 119
    .line 120
    :goto_2
    new-instance v2, Ljava/util/LinkedHashMap;

    .line 121
    .line 122
    invoke-direct {v2}, Ljava/util/LinkedHashMap;-><init>()V

    .line 123
    .line 124
    .line 125
    array-length v8, p1

    .line 126
    if-nez v8, :cond_6

    .line 127
    .line 128
    goto :goto_3

    .line 129
    :cond_6
    invoke-static {p1}, Lcom/apple/android/music/storeapi/bplist/e;->b([B)[B

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    new-instance v8, Ljava/lang/String;

    .line 134
    .line 135
    sget-object v9, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 136
    .line 137
    invoke-direct {v8, p1, v9}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 138
    .line 139
    .line 140
    const-string p1, "clientData"

    .line 141
    .line 142
    invoke-interface {v2, p1, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    :goto_3
    invoke-static {}, Lla/f0;->z()LP8/a;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    invoke-virtual {p1}, LP8/a;->a()Lcom/apple/android/music/foothill/impl/d;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    invoke-virtual {p1}, Lcom/apple/android/music/foothill/impl/d;->a()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 158
    .line 159
    .line 160
    move-result v8

    .line 161
    if-lez v8, :cond_7

    .line 162
    .line 163
    goto :goto_4

    .line 164
    :cond_7
    const/4 p1, 0x0

    .line 165
    :goto_4
    if-eqz p1, :cond_8

    .line 166
    .line 167
    const-string v8, "guid"

    .line 168
    .line 169
    invoke-interface {v2, v8, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    :cond_8
    if-ne p0, p2, :cond_9

    .line 173
    .line 174
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 175
    .line 176
    .line 177
    move-result-object p0

    .line 178
    const-string p1, "dsID"

    .line 179
    .line 180
    invoke-interface {v2, p1, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 184
    .line 185
    .line 186
    move-result-object p0

    .line 187
    invoke-virtual {p0}, Llb/b;->h()Llb/b$b;

    .line 188
    .line 189
    .line 190
    move-result-object p0

    .line 191
    iget-object p0, p0, Llb/b$b;->b:Lcom/apple/android/music/foothill/impl/e;

    .line 192
    .line 193
    sget-object p1, Lcom/apple/android/music/foothill/javanative/ADIInterface;->a:Lcom/apple/android/music/foothill/javanative/ADIInterface$Companion;

    .line 194
    .line 195
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 196
    .line 197
    .line 198
    sget-wide p1, Lcom/apple/android/music/foothill/javanative/ADIInterface;->i:J

    .line 199
    .line 200
    long-to-int p1, p1

    .line 201
    invoke-virtual {p0, p1, v6, v7}, Lcom/apple/android/music/foothill/impl/e;->g(IJ)[B

    .line 202
    .line 203
    .line 204
    move-result-object p0

    .line 205
    if-eqz p0, :cond_9

    .line 206
    .line 207
    array-length p1, p0

    .line 208
    if-lez p1, :cond_9

    .line 209
    .line 210
    const-string p1, "kbsync"

    .line 211
    .line 212
    invoke-interface {v2, p1, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 213
    .line 214
    .line 215
    :cond_9
    new-instance p0, Lcom/apple/android/music/storeapi/bplist/a;

    .line 216
    .line 217
    invoke-direct {p0}, Lcom/apple/android/music/storeapi/bplist/a;-><init>()V

    .line 218
    .line 219
    .line 220
    invoke-virtual {p0, v2}, Lcom/apple/android/music/storeapi/bplist/a;->a(Ljava/lang/Object;)V

    .line 221
    .line 222
    .line 223
    invoke-static {p0}, Lcom/apple/android/music/storeapi/bplist/i;->a(Lcom/apple/android/music/storeapi/bplist/a;)Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object p0

    .line 227
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 228
    .line 229
    .line 230
    sget-object p1, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 231
    .line 232
    const-string p2, "getBytes(...)"

    .line 233
    .line 234
    invoke-static {p0, p1, p2, v5}, LG4/c;->d(Ljava/lang/String;Ljava/nio/charset/Charset;Ljava/lang/String;Ltb/c$a;)Ltb/b;

    .line 235
    .line 236
    .line 237
    move-result-object p0

    .line 238
    iput-object v4, v0, LHb/o;->a:Lcom/apple/android/music/storeapi/model/responses/MachineDataProvisioningStatus$Companion;

    .line 239
    .line 240
    iput v3, v0, LHb/o;->c:I

    .line 241
    .line 242
    invoke-static {p0, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    move-result-object p2

    .line 246
    if-ne p2, v1, :cond_a

    .line 247
    .line 248
    return-object v1

    .line 249
    :cond_a
    move-object p0, v4

    .line 250
    :goto_5
    check-cast p2, Ltb/f;

    .line 251
    .line 252
    invoke-static {p2}, LH1/n;->i(Ltb/f;)V

    .line 253
    .line 254
    .line 255
    invoke-virtual {p0, p2}, Lcom/apple/android/music/storeapi/model/responses/MachineDataProvisioningStatus$Companion;->toMachineDataProvisioningStatus(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/MachineDataProvisioningStatus;

    .line 256
    .line 257
    .line 258
    move-result-object p0

    .line 259
    return-object p0
.end method
