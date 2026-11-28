.class public final Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsProvider;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsProvider;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0018\u00002\u00020\u0001B\'\u0008\u0000\u0012\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u00a2\u0006\u0004\u0008\u0008\u0010\tB\t\u0008\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\nB\u0017\u0008\u0016\u0012\u000c\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u000b\u00a2\u0006\u0004\u0008\u0008\u0010\rJ\u001e\u0010\u0012\u001a\u0008\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0096@\u00a2\u0006\u0004\u0008\u0012\u0010\u0013R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u0014R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010\u0015\u00a8\u0006\u0016"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsProvider;",
        "Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsProvider;",
        "Lje/e;",
        "googleApiAvailability",
        "Lkotlin/Function1;",
        "Landroid/content/Context;",
        "LKf/d;",
        "ageSignalsManagerFactory",
        "<init>",
        "(Lje/e;Loi/l;)V",
        "()V",
        "Lkotlin/Function0;",
        "makeAgeSignalsManager",
        "(Loi/a;)V",
        "Landroid/app/Activity;",
        "activity",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsResult;",
        "getAgeSignals",
        "(Landroid/app/Activity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Lje/e;",
        "Loi/l;",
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


# instance fields
.field private final ageSignalsManagerFactory:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Landroid/content/Context;",
            "LKf/d;",
            ">;"
        }
    .end annotation
.end field

.field private final googleApiAvailability:Lje/e;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    sget-object v0, Lje/e;->d:Lje/e;

    .line 2
    sget-object v1, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsProvider$1;->INSTANCE:Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsProvider$1;

    invoke-direct {p0, v0, v1}, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsProvider;-><init>(Lje/e;Loi/l;)V

    return-void
.end method

.method public constructor <init>(Lje/e;Loi/l;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lje/e;",
            "Loi/l<",
            "-",
            "Landroid/content/Context;",
            "+",
            "LKf/d;",
            ">;)V"
        }
    .end annotation

    const-string v0, "ageSignalsManagerFactory"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsProvider;->googleApiAvailability:Lje/e;

    .line 5
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsProvider;->ageSignalsManagerFactory:Loi/l;

    return-void
.end method

.method public constructor <init>(Loi/a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "+",
            "LKf/d;",
            ">;)V"
        }
    .end annotation

    const-string v0, "makeAgeSignalsManager"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v0, Lcom/apple/mediaservices/amskit/ageassurance/a;

    const/4 v1, 0x0

    invoke-direct {v0, v1, p1}, Lcom/apple/mediaservices/amskit/ageassurance/a;-><init>(ILoi/a;)V

    const/4 p1, 0x0

    invoke-direct {p0, p1, v0}, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsProvider;-><init>(Lje/e;Loi/l;)V

    return-void
.end method

.method private static final _init_$lambda$0(Loi/a;Landroid/content/Context;)LKf/d;
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, LKf/d;

    .line 11
    .line 12
    return-object p0
.end method

.method public static synthetic a(Loi/a;Landroid/content/Context;)LKf/d;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsProvider;->_init_$lambda$0(Loi/a;Landroid/content/Context;)LKf/d;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public getAgeSignals(Landroid/app/Activity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/app/Activity;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsResult;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsProvider$getAgeSignals$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsProvider$getAgeSignals$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsProvider$getAgeSignals$1;->label:I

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
    iput v1, v0, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsProvider$getAgeSignals$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsProvider$getAgeSignals$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsProvider$getAgeSignals$1;-><init>(Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsProvider;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsProvider$getAgeSignals$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsProvider$getAgeSignals$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x2

    .line 33
    const/4 v5, 0x1

    .line 34
    if-eqz v2, :cond_3

    .line 35
    .line 36
    if-eq v2, v5, :cond_2

    .line 37
    .line 38
    if-ne v2, v4, :cond_1

    .line 39
    .line 40
    iget-object p0, v0, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsProvider$getAgeSignals$1;->L$0:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p0, LKf/b;

    .line 43
    .line 44
    :try_start_0
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 45
    .line 46
    .line 47
    goto/16 :goto_4

    .line 48
    .line 49
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    .line 53
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p0

    .line 57
    :cond_2
    iget-object p0, v0, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsProvider$getAgeSignals$1;->L$0:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast p0, LKf/d;

    .line 60
    .line 61
    :try_start_1
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_3
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_2

    .line 62
    .line 63
    .line 64
    goto :goto_2

    .line 65
    :cond_3
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    iget-object p2, p0, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsProvider;->googleApiAvailability:Lje/e;

    .line 69
    .line 70
    if-eqz p2, :cond_4

    .line 71
    .line 72
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    sget v6, Lje/f;->a:I

    .line 77
    .line 78
    invoke-virtual {p2, v2, v6}, Lje/f;->b(Landroid/content/Context;I)I

    .line 79
    .line 80
    .line 81
    move-result p2

    .line 82
    goto :goto_1

    .line 83
    :cond_4
    move p2, v3

    .line 84
    :goto_1
    if-eqz p2, :cond_5

    .line 85
    .line 86
    sget-object p0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 87
    .line 88
    sget-object p1, Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsResult$PlayServicesUnavailable;->INSTANCE:Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsResult$PlayServicesUnavailable;

    .line 89
    .line 90
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    return-object p0

    .line 95
    :cond_5
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsProvider;->ageSignalsManagerFactory:Loi/l;

    .line 96
    .line 97
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 98
    .line 99
    .line 100
    move-result-object p2

    .line 101
    const-string v2, "getApplicationContext(...)"

    .line 102
    .line 103
    invoke-static {p2, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    invoke-interface {p0, p2}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    check-cast p0, LKf/d;

    .line 111
    .line 112
    :try_start_2
    new-instance p2, LKf/q;

    .line 113
    .line 114
    invoke-direct {p2, p1}, LKf/q;-><init>(Landroid/app/Activity;)V

    .line 115
    .line 116
    .line 117
    invoke-interface {p0, p2}, LKf/d;->a(LKf/q;)LVe/F;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    const-string p2, "requestAgeSignalsAccess(...)"

    .line 122
    .line 123
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    iput-object p0, v0, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsProvider$getAgeSignals$1;->L$0:Ljava/lang/Object;

    .line 127
    .line 128
    iput v5, v0, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsProvider$getAgeSignals$1;->label:I

    .line 129
    .line 130
    invoke-static {p1, v0}, Lcom/apple/mediaservices/amskit/utils/PlayExtensionsKt;->await(LVe/k;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object p2

    .line 134
    if-ne p2, v1, :cond_6

    .line 135
    .line 136
    goto :goto_3

    .line 137
    :cond_6
    :goto_2
    move-object p1, p2

    .line 138
    check-cast p1, LKf/b;
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_3
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    .line 139
    .line 140
    invoke-virtual {p1}, LKf/b;->a()Ljava/lang/Integer;

    .line 141
    .line 142
    .line 143
    move-result-object p2

    .line 144
    if-eqz p2, :cond_7

    .line 145
    .line 146
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 147
    .line 148
    .line 149
    move-result v3

    .line 150
    :cond_7
    if-eq v3, v5, :cond_8

    .line 151
    .line 152
    sget-object p0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 153
    .line 154
    new-instance p2, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsResult$NotShared;

    .line 155
    .line 156
    new-instance v0, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;

    .line 157
    .line 158
    const/4 v1, 0x0

    .line 159
    invoke-direct {v0, p1, v1}, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;-><init>(LKf/b;LKf/g;)V

    .line 160
    .line 161
    .line 162
    invoke-direct {p2, v0}, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsResult$NotShared;-><init>(Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {p0, p2}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 166
    .line 167
    .line 168
    move-result-object p0

    .line 169
    return-object p0

    .line 170
    :cond_8
    :try_start_3
    new-instance p2, LKf/f;

    .line 171
    .line 172
    const/4 v2, 0x0

    .line 173
    invoke-direct {p2, v2}, LKf/f;-><init>(I)V

    .line 174
    .line 175
    .line 176
    invoke-interface {p0, p2}, LKf/d;->b(LKf/f;)LVe/F;

    .line 177
    .line 178
    .line 179
    move-result-object p0

    .line 180
    const-string p2, "checkAgeSignals(...)"

    .line 181
    .line 182
    invoke-static {p0, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    iput-object p1, v0, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsProvider$getAgeSignals$1;->L$0:Ljava/lang/Object;

    .line 186
    .line 187
    iput v4, v0, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsProvider$getAgeSignals$1;->label:I

    .line 188
    .line 189
    invoke-static {p0, v0}, Lcom/apple/mediaservices/amskit/utils/PlayExtensionsKt;->await(LVe/k;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object p2

    .line 193
    if-ne p2, v1, :cond_9

    .line 194
    .line 195
    :goto_3
    return-object v1

    .line 196
    :cond_9
    move-object p0, p1

    .line 197
    :goto_4
    check-cast p2, LKf/g;
    :try_end_3
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3 .. :try_end_3} :catch_1
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    .line 198
    .line 199
    sget-object p1, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 200
    .line 201
    new-instance v0, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsResult$Shared;

    .line 202
    .line 203
    new-instance v1, Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignals;

    .line 204
    .line 205
    invoke-virtual {p2}, LKf/g;->a()Ljava/lang/Integer;

    .line 206
    .line 207
    .line 208
    move-result-object v2

    .line 209
    invoke-virtual {p2}, LKf/g;->c()Ljava/lang/Integer;

    .line 210
    .line 211
    .line 212
    move-result-object v3

    .line 213
    invoke-direct {v1, v2, v3}, Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignals;-><init>(Ljava/lang/Integer;Ljava/lang/Integer;)V

    .line 214
    .line 215
    .line 216
    new-instance v2, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;

    .line 217
    .line 218
    invoke-direct {v2, p0, p2}, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;-><init>(LKf/b;LKf/g;)V

    .line 219
    .line 220
    .line 221
    invoke-direct {v0, v1, v2}, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsResult$Shared;-><init>(Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignals;Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;)V

    .line 222
    .line 223
    .line 224
    invoke-virtual {p1, v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 225
    .line 226
    .line 227
    move-result-object p0

    .line 228
    return-object p0

    .line 229
    :catch_0
    move-exception v0

    .line 230
    move-object p0, v0

    .line 231
    move-object v4, p0

    .line 232
    goto :goto_5

    .line 233
    :catch_1
    move-exception v0

    .line 234
    move-object p0, v0

    .line 235
    goto :goto_6

    .line 236
    :goto_5
    sget-object p0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 237
    .line 238
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSException;

    .line 239
    .line 240
    sget-object v1, Lcom/apple/mediaservices/amskit/AMSErrorCode$Generic;->Unknown:Lcom/apple/mediaservices/amskit/AMSErrorCode$Generic;

    .line 241
    .line 242
    const/4 v3, 0x0

    .line 243
    const/4 v5, 0x0

    .line 244
    const-string v2, "Calling Google Play Age Signals failed"

    .line 245
    .line 246
    const/16 v6, 0x14

    .line 247
    .line 248
    const/4 v7, 0x0

    .line 249
    invoke-direct/range {v0 .. v7}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSErrorCode;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 250
    .line 251
    .line 252
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 253
    .line 254
    .line 255
    move-result-object p0

    .line 256
    return-object p0

    .line 257
    :goto_6
    throw p0

    .line 258
    :catch_2
    move-exception v0

    .line 259
    move-object p0, v0

    .line 260
    move-object v4, p0

    .line 261
    goto :goto_7

    .line 262
    :catch_3
    move-exception v0

    .line 263
    move-object p0, v0

    .line 264
    goto :goto_8

    .line 265
    :goto_7
    sget-object p0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 266
    .line 267
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSException;

    .line 268
    .line 269
    sget-object v1, Lcom/apple/mediaservices/amskit/AMSErrorCode$Generic;->Unknown:Lcom/apple/mediaservices/amskit/AMSErrorCode$Generic;

    .line 270
    .line 271
    const/4 v3, 0x0

    .line 272
    const/4 v5, 0x0

    .line 273
    const-string v2, "Requesting Google Play Age Signals Access failed"

    .line 274
    .line 275
    const/16 v6, 0x14

    .line 276
    .line 277
    const/4 v7, 0x0

    .line 278
    invoke-direct/range {v0 .. v7}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSErrorCode;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 279
    .line 280
    .line 281
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 282
    .line 283
    .line 284
    move-result-object p0

    .line 285
    return-object p0

    .line 286
    :goto_8
    throw p0
.end method
