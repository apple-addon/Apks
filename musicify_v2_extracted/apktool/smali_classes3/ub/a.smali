.class public final Lub/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lub/f;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lub/a$a;
    }
.end annotation


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:[Lwb/f;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-class v0, Lub/a;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, Lub/a;->a:Ljava/lang/String;

    .line 11
    .line 12
    sget-object v0, Lwb/f;->V1_5_Allways:Lwb/f;

    .line 13
    .line 14
    filled-new-array {v0}, [Lwb/f;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p0, Lub/a;->b:[Lwb/f;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final a(Lcom/apple/android/music/storeapi/modelprivate/Request;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/storeapi/modelprivate/Request;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object p2, p0, Lub/a;->b:[Lwb/f;

    .line 2
    .line 3
    array-length v0, p2

    .line 4
    const/4 v1, 0x0

    .line 5
    const/4 v2, 0x0

    .line 6
    move-object v3, v1

    .line 7
    move v4, v2

    .line 8
    move v5, v4

    .line 9
    move-object v2, v3

    .line 10
    :goto_0
    if-ge v4, v0, :cond_4

    .line 11
    .line 12
    aget-object v1, p2, v4

    .line 13
    .line 14
    sget-object v2, Lub/a$a;->a:[I

    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    aget v1, v2, v1

    .line 21
    .line 22
    const/4 v5, 0x1

    .line 23
    if-eq v1, v5, :cond_3

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    if-eq v1, v2, :cond_2

    .line 27
    .line 28
    const/4 v2, 0x3

    .line 29
    if-eq v1, v2, :cond_1

    .line 30
    .line 31
    const/4 v2, 0x4

    .line 32
    if-ne v1, v2, :cond_0

    .line 33
    .line 34
    sget-object v1, Lcom/apple/android/music/foothill/javanative/ADIInterface;->a:Lcom/apple/android/music/foothill/javanative/ADIInterface$Companion;

    .line 35
    .line 36
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    .line 38
    .line 39
    sget-wide v1, Lcom/apple/android/music/foothill/javanative/ADIInterface;->g:J

    .line 40
    .line 41
    new-instance v3, Ljava/lang/Long;

    .line 42
    .line 43
    invoke-direct {v3, v1, v2}, Ljava/lang/Long;-><init>(J)V

    .line 44
    .line 45
    .line 46
    const-string v1, "X-Apple-I-MD-M"

    .line 47
    .line 48
    const-string v2, "X-Apple-I-MD"

    .line 49
    .line 50
    :goto_1
    move-object v7, v2

    .line 51
    move-object v2, v1

    .line 52
    move-object v1, v3

    .line 53
    move-object v3, v7

    .line 54
    goto :goto_2

    .line 55
    :cond_0
    new-instance p0, Lai/n;

    .line 56
    .line 57
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 58
    .line 59
    .line 60
    throw p0

    .line 61
    :cond_1
    sget-object p0, Lcom/apple/android/music/foothill/javanative/ADIInterface;->a:Lcom/apple/android/music/foothill/javanative/ADIInterface$Companion;

    .line 62
    .line 63
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 64
    .line 65
    .line 66
    sget-wide p0, Lcom/apple/android/music/foothill/javanative/ADIInterface;->f:J

    .line 67
    .line 68
    new-instance p2, Ljava/lang/Long;

    .line 69
    .line 70
    invoke-direct {p2, p0, p1}, Ljava/lang/Long;-><init>(J)V

    .line 71
    .line 72
    .line 73
    new-instance p0, Lai/o;

    .line 74
    .line 75
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 76
    .line 77
    .line 78
    throw p0

    .line 79
    :cond_2
    sget-object v1, Lcom/apple/android/music/foothill/javanative/ADIInterface;->a:Lcom/apple/android/music/foothill/javanative/ADIInterface$Companion;

    .line 80
    .line 81
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 82
    .line 83
    .line 84
    sget-wide v1, Lcom/apple/android/music/foothill/javanative/ADIInterface;->f:J

    .line 85
    .line 86
    new-instance v3, Ljava/lang/Long;

    .line 87
    .line 88
    invoke-direct {v3, v1, v2}, Ljava/lang/Long;-><init>(J)V

    .line 89
    .line 90
    .line 91
    const-string v1, "X-Apple-AMD-M"

    .line 92
    .line 93
    const-string v2, "X-Apple-AMD"

    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_3
    invoke-static {}, LJ3/F;->b()J

    .line 97
    .line 98
    .line 99
    move-result-wide v1

    .line 100
    new-instance v3, Ljava/lang/Long;

    .line 101
    .line 102
    invoke-direct {v3, v1, v2}, Ljava/lang/Long;-><init>(J)V

    .line 103
    .line 104
    .line 105
    const-string v1, "X-Apple-MD-M"

    .line 106
    .line 107
    const-string v2, "X-Apple-MD"

    .line 108
    .line 109
    goto :goto_1

    .line 110
    :goto_2
    add-int/lit8 v4, v4, 0x1

    .line 111
    .line 112
    goto :goto_0

    .line 113
    :cond_4
    if-eqz v5, :cond_7

    .line 114
    .line 115
    if-eqz v1, :cond_7

    .line 116
    .line 117
    if-eqz v2, :cond_7

    .line 118
    .line 119
    if-eqz v3, :cond_7

    .line 120
    .line 121
    :try_start_0
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 122
    .line 123
    .line 124
    move-result-object p2

    .line 125
    invoke-virtual {p2}, Llb/b;->h()Llb/b$b;

    .line 126
    .line 127
    .line 128
    move-result-object p2

    .line 129
    iget-object p2, p2, Llb/b$b;->c:Lcom/apple/android/music/foothill/impl/a;

    .line 130
    .line 131
    invoke-virtual {v1}, Ljava/lang/Number;->longValue()J

    .line 132
    .line 133
    .line 134
    move-result-wide v4

    .line 135
    invoke-virtual {p2, v4, v5}, Lcom/apple/android/music/foothill/impl/a;->a(J)LS8/a;

    .line 136
    .line 137
    .line 138
    move-result-object p2

    .line 139
    iget-object v0, p2, LS8/a;->a:[B

    .line 140
    .line 141
    array-length v4, v0

    .line 142
    if-nez v4, :cond_5

    .line 143
    .line 144
    goto :goto_3

    .line 145
    :cond_5
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 146
    .line 147
    .line 148
    move-result-object v4

    .line 149
    invoke-static {v0}, Lcom/apple/android/music/storeapi/bplist/e;->b([B)[B

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    new-instance v5, Ljava/lang/String;

    .line 154
    .line 155
    sget-object v6, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 156
    .line 157
    invoke-direct {v5, v0, v6}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {v4, v2, v5}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->set(Ljava/lang/String;Ljava/lang/Object;)V

    .line 161
    .line 162
    .line 163
    :goto_3
    iget-object p2, p2, LS8/a;->b:[B

    .line 164
    .line 165
    array-length v0, p2

    .line 166
    if-nez v0, :cond_6

    .line 167
    .line 168
    goto :goto_4

    .line 169
    :cond_6
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 170
    .line 171
    .line 172
    move-result-object p1

    .line 173
    invoke-static {p2}, Lcom/apple/android/music/storeapi/bplist/e;->b([B)[B

    .line 174
    .line 175
    .line 176
    move-result-object p2

    .line 177
    new-instance v0, Ljava/lang/String;

    .line 178
    .line 179
    sget-object v2, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 180
    .line 181
    invoke-direct {v0, p2, v2}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 182
    .line 183
    .line 184
    invoke-virtual {p1, v3, v0}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->set(Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_0
    .catch LR8/b; {:try_start_0 .. :try_end_0} :catch_0

    .line 185
    .line 186
    .line 187
    goto :goto_4

    .line 188
    :catch_0
    move-exception p1

    .line 189
    new-instance p2, Ljava/lang/StringBuilder;

    .line 190
    .line 191
    const-string v0, "anisetteRequest("

    .line 192
    .line 193
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 197
    .line 198
    .line 199
    const-string v0, ") failed with "

    .line 200
    .line 201
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 202
    .line 203
    .line 204
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object p2

    .line 208
    iget-object p0, p0, Lub/a;->a:Ljava/lang/String;

    .line 209
    .line 210
    invoke-static {p0, p2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 211
    .line 212
    .line 213
    move-result p0

    .line 214
    invoke-static {p0}, LNj/K;->c(I)V

    .line 215
    .line 216
    .line 217
    :cond_7
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 218
    .line 219
    return-object p0
.end method

.method public final b(Lcom/apple/android/music/storeapi/modelprivate/Request;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string v0, "X-Apple-MD-M"

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->remove(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    const-string v0, "X-Apple-MD"

    .line 15
    .line 16
    invoke-virtual {p0, v0}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->remove(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    const-string v0, "X-Apple-AMD-M"

    .line 24
    .line 25
    invoke-virtual {p0, v0}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->remove(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    const-string v0, "X-Apple-AMD"

    .line 33
    .line 34
    invoke-virtual {p0, v0}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->remove(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    const-string v0, "X-Apple-I-MD-M"

    .line 42
    .line 43
    invoke-virtual {p0, v0}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->remove(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    const-string p1, "X-Apple-I-MD"

    .line 51
    .line 52
    invoke-virtual {p0, p1}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->remove(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    return-void
.end method
