.class public final Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$e$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$e;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LQj/h;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/icloud2/model/FamilySetupViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/icloud2/model/FamilySetupViewModel;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$e$b;->a:Lcom/apple/android/music/icloud2/model/FamilySetupViewModel;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final c(Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyResponse;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$e$b$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$e$b$a;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$e$b$a;->f:I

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
    iput v1, v0, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$e$b$a;->f:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$e$b$a;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$e$b$a;-><init>(Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$e$b;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$e$b$a;->d:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$e$b$a;->f:I

    .line 30
    .line 31
    const/4 v3, 0x3

    .line 32
    const/4 v4, 0x2

    .line 33
    const/4 v5, 0x0

    .line 34
    const/4 v6, 0x1

    .line 35
    if-eqz v2, :cond_4

    .line 36
    .line 37
    if-eq v2, v6, :cond_3

    .line 38
    .line 39
    if-eq v2, v4, :cond_2

    .line 40
    .line 41
    if-ne v2, v3, :cond_1

    .line 42
    .line 43
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    goto/16 :goto_a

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
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    goto/16 :goto_4

    .line 60
    .line 61
    :cond_3
    iget p0, v0, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$e$b$a;->c:I

    .line 62
    .line 63
    iget-object p1, v0, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$e$b$a;->b:Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyResponse;

    .line 64
    .line 65
    iget-object v2, v0, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$e$b$a;->a:Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$e$b;

    .line 66
    .line 67
    :try_start_0
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 68
    .line 69
    .line 70
    move p2, p0

    .line 71
    move-object p0, v2

    .line 72
    goto :goto_3

    .line 73
    :catch_0
    move-exception p2

    .line 74
    move-object v8, p2

    .line 75
    move p2, p0

    .line 76
    move-object p0, v2

    .line 77
    move-object v2, v8

    .line 78
    goto :goto_2

    .line 79
    :cond_4
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    if-eqz p1, :cond_5

    .line 83
    .line 84
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudBaseResponse;->getStatus()I

    .line 85
    .line 86
    .line 87
    move-result p2

    .line 88
    if-nez p2, :cond_5

    .line 89
    .line 90
    move p2, v6

    .line 91
    goto :goto_1

    .line 92
    :cond_5
    move p2, v5

    .line 93
    :goto_1
    if-eqz p2, :cond_6

    .line 94
    .line 95
    :try_start_1
    sget-object v2, LQb/a;->a:LQb/a;

    .line 96
    .line 97
    iput-object p0, v0, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$e$b$a;->a:Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$e$b;

    .line 98
    .line 99
    iput-object p1, v0, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$e$b$a;->b:Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyResponse;

    .line 100
    .line 101
    iput p2, v0, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$e$b$a;->c:I

    .line 102
    .line 103
    iput v6, v0, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$e$b$a;->f:I

    .line 104
    .line 105
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 106
    .line 107
    .line 108
    invoke-static {v6, v6, v0}, LQb/a;->c(ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v2
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 112
    if-ne v2, v1, :cond_6

    .line 113
    .line 114
    goto/16 :goto_9

    .line 115
    .line 116
    :catch_1
    move-exception v2

    .line 117
    :goto_2
    invoke-static {}, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v6

    .line 121
    const-string v7, "createFamily: subscription refresh failed, continuing"

    .line 122
    .line 123
    invoke-static {v6, v7, v2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 124
    .line 125
    .line 126
    move-result v2

    .line 127
    invoke-static {v2}, LNj/K;->c(I)V

    .line 128
    .line 129
    .line 130
    :cond_6
    :goto_3
    iget-object v2, p0, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$e$b;->a:Lcom/apple/android/music/icloud2/model/FamilySetupViewModel;

    .line 131
    .line 132
    invoke-static {v2}, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel;->access$get_state$p(Lcom/apple/android/music/icloud2/model/FamilySetupViewModel;)LQj/j0;

    .line 133
    .line 134
    .line 135
    move-result-object v2

    .line 136
    :cond_7
    invoke-interface {v2}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object v6

    .line 140
    move-object v7, v6

    .line 141
    check-cast v7, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$c;

    .line 142
    .line 143
    invoke-static {v7, v5}, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$c;->a(Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$c;Z)Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$c;

    .line 144
    .line 145
    .line 146
    move-result-object v7

    .line 147
    invoke-interface {v2, v6, v7}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    move-result v6

    .line 151
    if-eqz v6, :cond_7

    .line 152
    .line 153
    iget-object p0, p0, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$e$b;->a:Lcom/apple/android/music/icloud2/model/FamilySetupViewModel;

    .line 154
    .line 155
    const/4 v2, 0x0

    .line 156
    if-eqz p2, :cond_9

    .line 157
    .line 158
    invoke-static {p0}, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel;->access$get_createOutcome$p(Lcom/apple/android/music/icloud2/model/FamilySetupViewModel;)LPj/h;

    .line 159
    .line 160
    .line 161
    move-result-object p0

    .line 162
    sget-object p1, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$b$a;->a:Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$b$a;

    .line 163
    .line 164
    iput-object v2, v0, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$e$b$a;->a:Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$e$b;

    .line 165
    .line 166
    iput-object v2, v0, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$e$b$a;->b:Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyResponse;

    .line 167
    .line 168
    iput v4, v0, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$e$b$a;->f:I

    .line 169
    .line 170
    invoke-interface {p0, p1, v0}, LPj/w;->I(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object p0

    .line 174
    if-ne p0, v1, :cond_8

    .line 175
    .line 176
    goto :goto_9

    .line 177
    :cond_8
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 178
    .line 179
    return-object p0

    .line 180
    :cond_9
    if-eqz p1, :cond_a

    .line 181
    .line 182
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudBaseResponse;->getTitle()Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object p2

    .line 186
    goto :goto_5

    .line 187
    :cond_a
    move-object p2, v2

    .line 188
    :goto_5
    if-eqz p2, :cond_b

    .line 189
    .line 190
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 191
    .line 192
    .line 193
    move-result p2

    .line 194
    if-nez p2, :cond_d

    .line 195
    .line 196
    :cond_b
    if-eqz p1, :cond_c

    .line 197
    .line 198
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudBaseResponse;->getStatusMessage()Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object p2

    .line 202
    goto :goto_6

    .line 203
    :cond_c
    move-object p2, v2

    .line 204
    :goto_6
    if-eqz p2, :cond_11

    .line 205
    .line 206
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 207
    .line 208
    .line 209
    move-result p2

    .line 210
    if-nez p2, :cond_d

    .line 211
    .line 212
    goto :goto_b

    .line 213
    :cond_d
    invoke-static {p0}, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel;->access$get_createOutcome$p(Lcom/apple/android/music/icloud2/model/FamilySetupViewModel;)LPj/h;

    .line 214
    .line 215
    .line 216
    move-result-object p0

    .line 217
    new-instance p2, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$b$b;

    .line 218
    .line 219
    if-eqz p1, :cond_e

    .line 220
    .line 221
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudBaseResponse;->getTitle()Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object v4

    .line 225
    goto :goto_7

    .line 226
    :cond_e
    move-object v4, v2

    .line 227
    :goto_7
    if-eqz p1, :cond_f

    .line 228
    .line 229
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudBaseResponse;->getStatusMessage()Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    move-result-object p1

    .line 233
    goto :goto_8

    .line 234
    :cond_f
    move-object p1, v2

    .line 235
    :goto_8
    invoke-direct {p2, v4, p1}, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$b$b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 236
    .line 237
    .line 238
    iput-object v2, v0, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$e$b$a;->a:Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$e$b;

    .line 239
    .line 240
    iput-object v2, v0, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$e$b$a;->b:Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyResponse;

    .line 241
    .line 242
    iput v3, v0, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$e$b$a;->f:I

    .line 243
    .line 244
    invoke-interface {p0, p2, v0}, LPj/w;->I(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 245
    .line 246
    .line 247
    move-result-object p0

    .line 248
    if-ne p0, v1, :cond_10

    .line 249
    .line 250
    :goto_9
    return-object v1

    .line 251
    :cond_10
    :goto_a
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 252
    .line 253
    return-object p0

    .line 254
    :cond_11
    :goto_b
    invoke-static {}, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 255
    .line 256
    .line 257
    if-eqz p1, :cond_12

    .line 258
    .line 259
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudBaseResponse;->getErrorNumber()I

    .line 260
    .line 261
    .line 262
    move-result p0

    .line 263
    new-instance p2, Ljava/lang/Integer;

    .line 264
    .line 265
    invoke-direct {p2, p0}, Ljava/lang/Integer;-><init>(I)V

    .line 266
    .line 267
    .line 268
    :cond_12
    if-eqz p1, :cond_13

    .line 269
    .line 270
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudBaseResponse;->getTitle()Ljava/lang/String;

    .line 271
    .line 272
    .line 273
    :cond_13
    if-eqz p1, :cond_14

    .line 274
    .line 275
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudBaseResponse;->getStatusMessage()Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    :cond_14
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 279
    .line 280
    return-object p0
.end method

.method public final bridge synthetic emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyResponse;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$e$b;->c(Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
