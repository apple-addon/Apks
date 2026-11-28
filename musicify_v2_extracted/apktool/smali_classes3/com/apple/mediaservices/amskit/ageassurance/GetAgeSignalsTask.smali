.class public final Lcom/apple/mediaservices/amskit/ageassurance/GetAgeSignalsTask;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u00c6\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J6\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00052\u0006\u0010\u0007\u001a\u00020\u00082\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u000c2\u0006\u0010\r\u001a\u00020\u000eH\u0087@\u00a2\u0006\u0002\u0010\u000f\u00a8\u0006\u0010"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/ageassurance/GetAgeSignalsTask;",
        "",
        "<init>",
        "()V",
        "perform",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals;",
        "activity",
        "Landroid/app/Activity;",
        "amsKit",
        "Lcom/apple/mediaservices/amskit/AMSKit;",
        "account",
        "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
        "bag",
        "Lcom/apple/mediaservices/amskit/bag/BagService;",
        "(Landroid/app/Activity;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/bag/BagService;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "AMSKit_fullRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final INSTANCE:Lcom/apple/mediaservices/amskit/ageassurance/GetAgeSignalsTask;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/ageassurance/GetAgeSignalsTask;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/mediaservices/amskit/ageassurance/GetAgeSignalsTask;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/mediaservices/amskit/ageassurance/GetAgeSignalsTask;->INSTANCE:Lcom/apple/mediaservices/amskit/ageassurance/GetAgeSignalsTask;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic a(Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;Lcom/apple/mediaservices/amskit/bindings/AgeSignalsOptional;)Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amskit/ageassurance/GetAgeSignalsTask;->perform$lambda$2$lambda$1(Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;Lcom/apple/mediaservices/amskit/bindings/AgeSignalsOptional;)Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final perform$lambda$2$lambda$1(Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;Lcom/apple/mediaservices/amskit/bindings/AgeSignalsOptional;)Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals;
    .locals 2

    .line 1
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/AgeSignalsOptional;->has_value()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    sget-object v0, Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals;->Companion:Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals$Companion;

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/AgeSignalsOptional;->get()Lcom/apple/mediaservices/amskit/bindings/AgeSignals;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const-string v1, "get(...)"

    .line 14
    .line 15
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, p1, p0}, Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals$Companion;->fromNative(Lcom/apple/mediaservices/amskit/bindings/AgeSignals;Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;)Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0

    .line 23
    :cond_0
    const/4 p0, 0x0

    .line 24
    return-object p0
.end method


# virtual methods
.method public final perform(Landroid/app/Activity;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/bag/BagService;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/app/Activity;",
            "Lcom/apple/mediaservices/amskit/AMSKit;",
            "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
            "Lcom/apple/mediaservices/amskit/bag/BagService;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p5, Lcom/apple/mediaservices/amskit/ageassurance/GetAgeSignalsTask$perform$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p5

    .line 6
    check-cast v0, Lcom/apple/mediaservices/amskit/ageassurance/GetAgeSignalsTask$perform$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/mediaservices/amskit/ageassurance/GetAgeSignalsTask$perform$1;->label:I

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
    iput v1, v0, Lcom/apple/mediaservices/amskit/ageassurance/GetAgeSignalsTask$perform$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/ageassurance/GetAgeSignalsTask$perform$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p5}, Lcom/apple/mediaservices/amskit/ageassurance/GetAgeSignalsTask$perform$1;-><init>(Lcom/apple/mediaservices/amskit/ageassurance/GetAgeSignalsTask;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Lcom/apple/mediaservices/amskit/ageassurance/GetAgeSignalsTask$perform$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p5, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Lcom/apple/mediaservices/amskit/ageassurance/GetAgeSignalsTask$perform$1;->label:I

    .line 30
    .line 31
    const/4 v2, 0x2

    .line 32
    const/4 v3, 0x1

    .line 33
    const/4 v4, 0x0

    .line 34
    if-eqz v1, :cond_3

    .line 35
    .line 36
    if-eq v1, v3, :cond_2

    .line 37
    .line 38
    if-ne v1, v2, :cond_1

    .line 39
    .line 40
    iget-object p1, v0, Lcom/apple/mediaservices/amskit/ageassurance/GetAgeSignalsTask$perform$1;->L$1:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p1, Ljava/lang/AutoCloseable;

    .line 43
    .line 44
    iget-object p2, v0, Lcom/apple/mediaservices/amskit/ageassurance/GetAgeSignalsTask$perform$1;->L$0:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast p2, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;

    .line 47
    .line 48
    :try_start_0
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 49
    .line 50
    .line 51
    goto/16 :goto_5

    .line 52
    .line 53
    :catchall_0
    move-exception v0

    .line 54
    move-object p0, v0

    .line 55
    goto/16 :goto_6

    .line 56
    .line 57
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 58
    .line 59
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 60
    .line 61
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    throw p0

    .line 65
    :cond_2
    iget-object p1, v0, Lcom/apple/mediaservices/amskit/ageassurance/GetAgeSignalsTask$perform$1;->L$2:Ljava/lang/Object;

    .line 66
    .line 67
    move-object p4, p1

    .line 68
    check-cast p4, Lcom/apple/mediaservices/amskit/bag/BagService;

    .line 69
    .line 70
    iget-object p1, v0, Lcom/apple/mediaservices/amskit/ageassurance/GetAgeSignalsTask$perform$1;->L$1:Ljava/lang/Object;

    .line 71
    .line 72
    move-object p3, p1

    .line 73
    check-cast p3, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 74
    .line 75
    iget-object p1, v0, Lcom/apple/mediaservices/amskit/ageassurance/GetAgeSignalsTask$perform$1;->L$0:Ljava/lang/Object;

    .line 76
    .line 77
    move-object p2, p1

    .line 78
    check-cast p2, Lcom/apple/mediaservices/amskit/AMSKit;

    .line 79
    .line 80
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    goto :goto_1

    .line 84
    :cond_3
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/AMSKit;->getExternalAgeSignalsProvider()Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsProvider;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    iput-object p2, v0, Lcom/apple/mediaservices/amskit/ageassurance/GetAgeSignalsTask$perform$1;->L$0:Ljava/lang/Object;

    .line 92
    .line 93
    iput-object p3, v0, Lcom/apple/mediaservices/amskit/ageassurance/GetAgeSignalsTask$perform$1;->L$1:Ljava/lang/Object;

    .line 94
    .line 95
    iput-object p4, v0, Lcom/apple/mediaservices/amskit/ageassurance/GetAgeSignalsTask$perform$1;->L$2:Ljava/lang/Object;

    .line 96
    .line 97
    iput v3, v0, Lcom/apple/mediaservices/amskit/ageassurance/GetAgeSignalsTask$perform$1;->label:I

    .line 98
    .line 99
    invoke-interface {p0, p1, v0}, Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsProvider;->getAgeSignals(Landroid/app/Activity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    if-ne p0, p5, :cond_4

    .line 104
    .line 105
    goto/16 :goto_4

    .line 106
    .line 107
    :cond_4
    :goto_1
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 108
    .line 109
    instance-of p1, p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 110
    .line 111
    if-eqz p1, :cond_a

    .line 112
    .line 113
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 114
    .line 115
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object p0

    .line 119
    check-cast p0, Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsResult;

    .line 120
    .line 121
    instance-of p1, p0, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsResult$Shared;

    .line 122
    .line 123
    if-eqz p1, :cond_5

    .line 124
    .line 125
    check-cast p0, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsResult$Shared;

    .line 126
    .line 127
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsResult$Shared;->getSignals()Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignals;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsResult$Shared;->getGoogleSignals()Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;

    .line 132
    .line 133
    .line 134
    move-result-object p0

    .line 135
    new-instance v1, Lkotlin/Pair;

    .line 136
    .line 137
    invoke-direct {v1, p1, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 138
    .line 139
    .line 140
    goto :goto_3

    .line 141
    :cond_5
    instance-of p1, p0, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsResult$NotShared;

    .line 142
    .line 143
    if-eqz p1, :cond_6

    .line 144
    .line 145
    check-cast p0, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsResult$NotShared;

    .line 146
    .line 147
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsResult$NotShared;->getGoogleSignals()Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;

    .line 148
    .line 149
    .line 150
    move-result-object p0

    .line 151
    new-instance v1, Lkotlin/Pair;

    .line 152
    .line 153
    invoke-direct {v1, v4, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 154
    .line 155
    .line 156
    goto :goto_3

    .line 157
    :cond_6
    sget-object p1, Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsResult$NoAgeSignals;->INSTANCE:Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsResult$NoAgeSignals;

    .line 158
    .line 159
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 160
    .line 161
    .line 162
    move-result p1

    .line 163
    if-nez p1, :cond_8

    .line 164
    .line 165
    sget-object p1, Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsResult$PlayServicesUnavailable;->INSTANCE:Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsResult$PlayServicesUnavailable;

    .line 166
    .line 167
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 168
    .line 169
    .line 170
    move-result p0

    .line 171
    if-eqz p0, :cond_7

    .line 172
    .line 173
    goto :goto_2

    .line 174
    :cond_7
    new-instance p0, Lai/n;

    .line 175
    .line 176
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 177
    .line 178
    .line 179
    throw p0

    .line 180
    :cond_8
    :goto_2
    new-instance v1, Lkotlin/Pair;

    .line 181
    .line 182
    invoke-direct {v1, v4, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 183
    .line 184
    .line 185
    :goto_3
    invoke-virtual {v1}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object p0

    .line 189
    check-cast p0, Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignals;

    .line 190
    .line 191
    invoke-virtual {v1}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object p1

    .line 195
    check-cast p1, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;

    .line 196
    .line 197
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsNativeKt;->toNativeExternalSignals(Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignals;)Lcom/apple/mediaservices/amskit/bindings/ExternalAgeSignalsOptional;

    .line 198
    .line 199
    .line 200
    move-result-object p0

    .line 201
    :try_start_1
    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/AMSKit;->getSessionOrThrow()Lcom/apple/mediaservices/amskit/bindings/Session;

    .line 202
    .line 203
    .line 204
    move-result-object p2

    .line 205
    invoke-virtual {p3}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;

    .line 206
    .line 207
    .line 208
    move-result-object p3

    .line 209
    const-string v1, "null cannot be cast to non-null type com.apple.mediaservices.amskit.bag.BagServiceImpl"

    .line 210
    .line 211
    invoke-static {p4, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 212
    .line 213
    .line 214
    check-cast p4, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;

    .line 215
    .line 216
    invoke-virtual {p4}, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;->getBag()Lcom/apple/mediaservices/amskit/bindings/BagService;

    .line 217
    .line 218
    .line 219
    move-result-object p4

    .line 220
    invoke-static {p2, p3, p4, p0}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore;->performGetAgeSignalsTask(Lcom/apple/mediaservices/amskit/bindings/Session;Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;Lcom/apple/mediaservices/amskit/bindings/BagService;Lcom/apple/mediaservices/amskit/bindings/ExternalAgeSignalsOptional;)Lcom/apple/mediaservices/amskit/bindings/AgeSignalsOptionalTask;

    .line 221
    .line 222
    .line 223
    move-result-object p2

    .line 224
    iput-object p1, v0, Lcom/apple/mediaservices/amskit/ageassurance/GetAgeSignalsTask$perform$1;->L$0:Ljava/lang/Object;

    .line 225
    .line 226
    iput-object p0, v0, Lcom/apple/mediaservices/amskit/ageassurance/GetAgeSignalsTask$perform$1;->L$1:Ljava/lang/Object;

    .line 227
    .line 228
    iput-object v4, v0, Lcom/apple/mediaservices/amskit/ageassurance/GetAgeSignalsTask$perform$1;->L$2:Ljava/lang/Object;

    .line 229
    .line 230
    iput v2, v0, Lcom/apple/mediaservices/amskit/ageassurance/GetAgeSignalsTask$perform$1;->label:I

    .line 231
    .line 232
    invoke-virtual {p2, v4, v0}, Lcom/apple/mediaservices/amskit/bindings/Task;->await(Lorg/bytedeco/javacpp/Pointer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 233
    .line 234
    .line 235
    move-result-object p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 236
    if-ne p2, p5, :cond_9

    .line 237
    .line 238
    :goto_4
    return-object p5

    .line 239
    :cond_9
    move-object v6, p1

    .line 240
    move-object p1, p0

    .line 241
    move-object p0, p2

    .line 242
    move-object p2, v6

    .line 243
    :goto_5
    :try_start_2
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 244
    .line 245
    new-instance p3, LFj/n;

    .line 246
    .line 247
    const/16 p4, 0x8

    .line 248
    .line 249
    invoke-direct {p3, p2, p4}, LFj/n;-><init>(Ljava/lang/Object;I)V

    .line 250
    .line 251
    .line 252
    invoke-static {p0, p3}, Lcom/apple/mediaservices/amskit/bindings/ExpectedKt;->map(Lcom/apple/mediaservices/amskit/bindings/Expected;Loi/l;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 253
    .line 254
    .line 255
    move-result-object p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 256
    invoke-static {p1, v4}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 257
    .line 258
    .line 259
    return-object p0

    .line 260
    :catchall_1
    move-exception v0

    .line 261
    move-object p1, v0

    .line 262
    move-object v6, p1

    .line 263
    move-object p1, p0

    .line 264
    move-object p0, v6

    .line 265
    :goto_6
    :try_start_3
    throw p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 266
    :catchall_2
    move-exception v0

    .line 267
    move-object p2, v0

    .line 268
    invoke-static {p1, p0}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 269
    .line 270
    .line 271
    throw p2

    .line 272
    :cond_a
    instance-of p1, p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 273
    .line 274
    if-eqz p1, :cond_b

    .line 275
    .line 276
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 277
    .line 278
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 279
    .line 280
    .line 281
    move-result-object v4

    .line 282
    sget-object p0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 283
    .line 284
    sget-object v1, Lcom/apple/mediaservices/amskit/AMSErrorCode$AgeAssurance;->ExternalAgeSignalsProviderFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$AgeAssurance;

    .line 285
    .line 286
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSException;

    .line 287
    .line 288
    const/4 v5, 0x0

    .line 289
    const-string v2, "Getting external age signals failed"

    .line 290
    .line 291
    const-string v3, ""

    .line 292
    .line 293
    invoke-direct/range {v0 .. v5}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSErrorCode;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V

    .line 294
    .line 295
    .line 296
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 297
    .line 298
    .line 299
    move-result-object p0

    .line 300
    return-object p0

    .line 301
    :cond_b
    new-instance p0, Lai/n;

    .line 302
    .line 303
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 304
    .line 305
    .line 306
    throw p0
.end method
