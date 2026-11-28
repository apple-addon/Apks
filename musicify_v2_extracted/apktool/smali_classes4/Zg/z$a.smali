.class public final LZg/z$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LZg/z;->a(LZg/v;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.google.firebase.sessions.SessionFirelogPublisherImpl$logSession$1"
    f = "SessionFirelogPublisher.kt"
    l = {
        0x3f,
        0x40,
        0x46
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:LZg/o;

.field public b:LZg/z;

.field public c:LZg/x;

.field public d:Lkg/f;

.field public e:LZg/v;

.field public f:Lbh/f;

.field public g:I

.field public final synthetic h:LZg/z;

.field public final synthetic j:LZg/v;


# direct methods
.method public constructor <init>(LZg/z;LZg/v;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LZg/z;",
            "LZg/v;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LZg/z$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LZg/z$a;->h:LZg/z;

    .line 2
    .line 3
    iput-object p2, p0, LZg/z$a;->j:LZg/v;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p1, LZg/z$a;

    .line 2
    .line 3
    iget-object v0, p0, LZg/z$a;->h:LZg/z;

    .line 4
    .line 5
    iget-object p0, p0, LZg/z$a;->j:LZg/v;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, LZg/z$a;-><init>(LZg/z;LZg/v;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LZg/z$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LZg/z$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LZg/z$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 4
    .line 5
    iget v2, v0, LZg/z$a;->g:I

    .line 6
    .line 7
    const/4 v3, 0x3

    .line 8
    const/4 v4, 0x2

    .line 9
    const/4 v5, 0x1

    .line 10
    iget-object v6, v0, LZg/z$a;->h:LZg/z;

    .line 11
    .line 12
    if-eqz v2, :cond_3

    .line 13
    .line 14
    if-eq v2, v5, :cond_2

    .line 15
    .line 16
    if-eq v2, v4, :cond_1

    .line 17
    .line 18
    if-ne v2, v3, :cond_0

    .line 19
    .line 20
    iget-object v1, v0, LZg/z$a;->f:Lbh/f;

    .line 21
    .line 22
    iget-object v2, v0, LZg/z$a;->e:LZg/v;

    .line 23
    .line 24
    iget-object v3, v0, LZg/z$a;->d:Lkg/f;

    .line 25
    .line 26
    iget-object v4, v0, LZg/z$a;->c:LZg/x;

    .line 27
    .line 28
    iget-object v6, v0, LZg/z$a;->b:LZg/z;

    .line 29
    .line 30
    iget-object v0, v0, LZg/z$a;->a:LZg/o;

    .line 31
    .line 32
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    move-object v9, v2

    .line 36
    move-object v2, v0

    .line 37
    move-object/from16 v0, p1

    .line 38
    .line 39
    goto :goto_3

    .line 40
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    .line 44
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw v0

    .line 48
    :cond_1
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    move-object/from16 v2, p1

    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_2
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    move-object/from16 v2, p1

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_3
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    iput v5, v0, LZg/z$a;->g:I

    .line 64
    .line 65
    invoke-static {v6, v0}, LZg/z;->b(LZg/z;Lgi/c;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    if-ne v2, v1, :cond_4

    .line 70
    .line 71
    goto :goto_2

    .line 72
    :cond_4
    :goto_0
    check-cast v2, Ljava/lang/Boolean;

    .line 73
    .line 74
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 75
    .line 76
    .line 77
    move-result v2

    .line 78
    if-eqz v2, :cond_b

    .line 79
    .line 80
    sget-object v2, LZg/o;->c:LZg/o$a;

    .line 81
    .line 82
    iget-object v5, v6, LZg/z;->b:LQg/g;

    .line 83
    .line 84
    iput v4, v0, LZg/z$a;->g:I

    .line 85
    .line 86
    invoke-virtual {v2, v5, v0}, LZg/o$a;->a(LQg/g;Lgi/c;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    if-ne v2, v1, :cond_5

    .line 91
    .line 92
    goto :goto_2

    .line 93
    :cond_5
    :goto_1
    check-cast v2, LZg/o;

    .line 94
    .line 95
    sget-object v4, LZg/x;->a:LZg/x;

    .line 96
    .line 97
    iget-object v5, v6, LZg/z;->a:Lkg/f;

    .line 98
    .line 99
    iget-object v7, v6, LZg/z;->c:Lbh/f;

    .line 100
    .line 101
    sget-object v8, Lah/a;->a:Lah/a;

    .line 102
    .line 103
    iput-object v2, v0, LZg/z$a;->a:LZg/o;

    .line 104
    .line 105
    iput-object v6, v0, LZg/z$a;->b:LZg/z;

    .line 106
    .line 107
    iput-object v4, v0, LZg/z$a;->c:LZg/x;

    .line 108
    .line 109
    iput-object v5, v0, LZg/z$a;->d:Lkg/f;

    .line 110
    .line 111
    iget-object v9, v0, LZg/z$a;->j:LZg/v;

    .line 112
    .line 113
    iput-object v9, v0, LZg/z$a;->e:LZg/v;

    .line 114
    .line 115
    iput-object v7, v0, LZg/z$a;->f:Lbh/f;

    .line 116
    .line 117
    iput v3, v0, LZg/z$a;->g:I

    .line 118
    .line 119
    invoke-virtual {v8, v0}, Lah/a;->b(Lgi/c;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    if-ne v0, v1, :cond_6

    .line 124
    .line 125
    :goto_2
    return-object v1

    .line 126
    :cond_6
    move-object v3, v5

    .line 127
    move-object v1, v7

    .line 128
    :goto_3
    check-cast v0, Ljava/util/Map;

    .line 129
    .line 130
    iget-object v5, v2, LZg/o;->a:Ljava/lang/String;

    .line 131
    .line 132
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 133
    .line 134
    .line 135
    const-string v4, "firebaseApp"

    .line 136
    .line 137
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    const-string v4, "sessionDetails"

    .line 141
    .line 142
    invoke-static {v9, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    const-string v4, "sessionsSettings"

    .line 146
    .line 147
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    const-string v4, "subscribers"

    .line 151
    .line 152
    invoke-static {v0, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    iget-object v2, v2, LZg/o;->b:Ljava/lang/String;

    .line 156
    .line 157
    const-string v4, "firebaseAuthenticationToken"

    .line 158
    .line 159
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    new-instance v4, LZg/w;

    .line 163
    .line 164
    sget-object v7, LZg/k;->SESSION_START:LZg/k;

    .line 165
    .line 166
    new-instance v10, LZg/D;

    .line 167
    .line 168
    new-instance v8, LZg/j;

    .line 169
    .line 170
    sget-object v11, Lah/c$a;->PERFORMANCE:Lah/c$a;

    .line 171
    .line 172
    invoke-interface {v0, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object v11

    .line 176
    check-cast v11, Lah/c;

    .line 177
    .line 178
    if-nez v11, :cond_7

    .line 179
    .line 180
    sget-object v11, LZg/i;->COLLECTION_SDK_NOT_INSTALLED:LZg/i;

    .line 181
    .line 182
    goto :goto_4

    .line 183
    :cond_7
    invoke-interface {v11}, Lah/c;->a()Z

    .line 184
    .line 185
    .line 186
    move-result v11

    .line 187
    if-eqz v11, :cond_8

    .line 188
    .line 189
    sget-object v11, LZg/i;->COLLECTION_ENABLED:LZg/i;

    .line 190
    .line 191
    goto :goto_4

    .line 192
    :cond_8
    sget-object v11, LZg/i;->COLLECTION_DISABLED:LZg/i;

    .line 193
    .line 194
    :goto_4
    sget-object v12, Lah/c$a;->CRASHLYTICS:Lah/c$a;

    .line 195
    .line 196
    invoke-interface {v0, v12}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object v0

    .line 200
    check-cast v0, Lah/c;

    .line 201
    .line 202
    if-nez v0, :cond_9

    .line 203
    .line 204
    sget-object v0, LZg/i;->COLLECTION_SDK_NOT_INSTALLED:LZg/i;

    .line 205
    .line 206
    goto :goto_5

    .line 207
    :cond_9
    invoke-interface {v0}, Lah/c;->a()Z

    .line 208
    .line 209
    .line 210
    move-result v0

    .line 211
    if-eqz v0, :cond_a

    .line 212
    .line 213
    sget-object v0, LZg/i;->COLLECTION_ENABLED:LZg/i;

    .line 214
    .line 215
    goto :goto_5

    .line 216
    :cond_a
    sget-object v0, LZg/i;->COLLECTION_DISABLED:LZg/i;

    .line 217
    .line 218
    :goto_5
    invoke-virtual {v1}, Lbh/f;->a()D

    .line 219
    .line 220
    .line 221
    move-result-wide v12

    .line 222
    invoke-direct {v8, v11, v0, v12, v13}, LZg/j;-><init>(LZg/i;LZg/i;D)V

    .line 223
    .line 224
    .line 225
    iget-object v11, v9, LZg/v;->a:Ljava/lang/String;

    .line 226
    .line 227
    iget-object v12, v9, LZg/v;->b:Ljava/lang/String;

    .line 228
    .line 229
    iget v13, v9, LZg/v;->c:I

    .line 230
    .line 231
    iget-wide v14, v9, LZg/v;->d:J

    .line 232
    .line 233
    move-object/from16 v18, v2

    .line 234
    .line 235
    move-object/from16 v17, v5

    .line 236
    .line 237
    move-object/from16 v16, v8

    .line 238
    .line 239
    invoke-direct/range {v10 .. v18}, LZg/D;-><init>(Ljava/lang/String;Ljava/lang/String;IJLZg/j;Ljava/lang/String;Ljava/lang/String;)V

    .line 240
    .line 241
    .line 242
    invoke-static {v3}, LZg/x;->a(Lkg/f;)LZg/b;

    .line 243
    .line 244
    .line 245
    move-result-object v0

    .line 246
    invoke-direct {v4, v7, v10, v0}, LZg/w;-><init>(LZg/k;LZg/D;LZg/b;)V

    .line 247
    .line 248
    .line 249
    sget v0, LZg/z;->g:I

    .line 250
    .line 251
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 252
    .line 253
    .line 254
    :try_start_0
    iget-object v0, v6, LZg/z;->d:LJ4/n2;

    .line 255
    .line 256
    invoke-virtual {v0, v4}, LJ4/n2;->b(LZg/w;)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 257
    .line 258
    .line 259
    :catch_0
    :cond_b
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 260
    .line 261
    return-object v0
.end method
