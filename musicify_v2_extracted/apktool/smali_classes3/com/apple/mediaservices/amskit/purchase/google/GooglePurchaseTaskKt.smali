.class public final Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTaskKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u001a-\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u0003*\u00020\u00002\u0008\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u001a\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0010\u001a1\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u000c\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u00140\u0013H\u0082\u0008\u0082\u0002\u0008\n\u0006\u0008\u0000\u001a\u0002\u0010\u0001\u00a2\u0006\u0004\u0008\u0016\u0010\u0017\u001a9\u0010\u001b\u001a\u00020\u000e\"\u0004\u0008\u0000\u0010\u0018*\u0008\u0012\u0004\u0012\u00028\u00000\u00192\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c2\u0008\u0010\u001a\u001a\u0004\u0018\u00018\u0000H\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u001c\"\u0014\u0010\u001d\u001a\u00020\u000c8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u001d\u0010\u001e\u00a8\u0006\u001f"
    }
    d2 = {
        "Lcom/android/billingclient/api/e;",
        "Lcom/apple/mediaservices/amskit/purchase/google/OfferTag;",
        "offerTag",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "Lkotlin/Pair;",
        "Lcom/android/billingclient/api/e$d;",
        "Lcom/android/billingclient/api/e$b;",
        "getOfferByTag-RCouACE",
        "(Lcom/android/billingclient/api/e;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "getOfferByTag",
        "Lcom/android/billingclient/api/d;",
        "billingResult",
        "",
        "context",
        "",
        "requireSuccessfulBillingResult",
        "(Lcom/android/billingclient/api/d;Ljava/lang/String;)V",
        "",
        "value",
        "Lkotlin/Function0;",
        "",
        "lazyMessage",
        "requireOrPurchaseError",
        "(ZLoi/a;)V",
        "T",
        "LNj/j;",
        "result",
        "resumeWithBillingErrorCheck",
        "(LNj/j;Lcom/android/billingclient/api/d;Ljava/lang/String;Ljava/lang/Object;)V",
        "TAG",
        "Ljava/lang/String;",
        "AMSKit_fullRelease"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "GooglePurchaseTask"


# direct methods
.method public static final synthetic access$requireSuccessfulBillingResult(Lcom/android/billingclient/api/d;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTaskKt;->requireSuccessfulBillingResult(Lcom/android/billingclient/api/d;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$resumeWithBillingErrorCheck(LNj/j;Lcom/android/billingclient/api/d;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTaskKt;->resumeWithBillingErrorCheck(LNj/j;Lcom/android/billingclient/api/d;Ljava/lang/String;Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final getOfferByTag-RCouACE(Lcom/android/billingclient/api/e;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/Expected;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/android/billingclient/api/e;",
            "Ljava/lang/String;",
            ")",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lkotlin/Pair<",
            "Lcom/android/billingclient/api/e$d;",
            "Lcom/android/billingclient/api/e$b;",
            ">;>;"
        }
    .end annotation

    .line 1
    const-string v0, "$this$getOfferByTag"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v1, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iget-object p0, p0, Lcom/android/billingclient/api/e;->j:Ljava/util/ArrayList;

    .line 10
    .line 11
    if-eqz p1, :cond_2

    .line 12
    .line 13
    if-eqz p0, :cond_5

    .line 14
    .line 15
    :try_start_0
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-eqz v2, :cond_1

    .line 24
    .line 25
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    move-object v3, v2

    .line 30
    check-cast v3, Lcom/android/billingclient/api/e$d;

    .line 31
    .line 32
    iget-object v3, v3, Lcom/android/billingclient/api/e$d;->e:Ljava/util/ArrayList;

    .line 33
    .line 34
    invoke-virtual {v3, p1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    if-eqz v3, :cond_0

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :goto_0
    move-object v7, p0

    .line 42
    goto/16 :goto_7

    .line 43
    .line 44
    :catchall_0
    move-exception v0

    .line 45
    move-object p0, v0

    .line 46
    goto :goto_0

    .line 47
    :catch_0
    move-exception v0

    .line 48
    move-object p0, v0

    .line 49
    goto/16 :goto_8

    .line 50
    .line 51
    :cond_1
    move-object v2, v0

    .line 52
    :goto_1
    check-cast v2, Lcom/android/billingclient/api/e$d;

    .line 53
    .line 54
    goto :goto_3

    .line 55
    :cond_2
    if-eqz p0, :cond_5

    .line 56
    .line 57
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    :cond_3
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    if-eqz v2, :cond_4

    .line 66
    .line 67
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    move-object v3, v2

    .line 72
    check-cast v3, Lcom/android/billingclient/api/e$d;

    .line 73
    .line 74
    iget-object v3, v3, Lcom/android/billingclient/api/e$d;->e:Ljava/util/ArrayList;

    .line 75
    .line 76
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    .line 77
    .line 78
    .line 79
    move-result v3

    .line 80
    if-eqz v3, :cond_3

    .line 81
    .line 82
    goto :goto_2

    .line 83
    :cond_4
    move-object v2, v0

    .line 84
    :goto_2
    check-cast v2, Lcom/android/billingclient/api/e$d;

    .line 85
    .line 86
    goto :goto_3

    .line 87
    :cond_5
    move-object v2, v0

    .line 88
    :goto_3
    if-eqz v2, :cond_b

    .line 89
    .line 90
    iget-object p0, v2, Lcom/android/billingclient/api/e$d;->d:Lcom/android/billingclient/api/e$c;

    .line 91
    .line 92
    iget-object p0, p0, Lcom/android/billingclient/api/e$c;->a:Ljava/util/ArrayList;

    .line 93
    .line 94
    const-string p1, "getPricingPhaseList(...)"

    .line 95
    .line 96
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 104
    .line 105
    .line 106
    move-result p1

    .line 107
    if-nez p1, :cond_6

    .line 108
    .line 109
    goto :goto_5

    .line 110
    :cond_6
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 115
    .line 116
    .line 117
    move-result v0

    .line 118
    if-nez v0, :cond_7

    .line 119
    .line 120
    :goto_4
    move-object v0, p1

    .line 121
    goto :goto_5

    .line 122
    :cond_7
    move-object v0, p1

    .line 123
    check-cast v0, Lcom/android/billingclient/api/e$b;

    .line 124
    .line 125
    iget-wide v3, v0, Lcom/android/billingclient/api/e$b;->b:J

    .line 126
    .line 127
    :cond_8
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    move-object v5, v0

    .line 132
    check-cast v5, Lcom/android/billingclient/api/e$b;

    .line 133
    .line 134
    iget-wide v5, v5, Lcom/android/billingclient/api/e$b;->b:J

    .line 135
    .line 136
    cmp-long v7, v3, v5

    .line 137
    .line 138
    if-lez v7, :cond_9

    .line 139
    .line 140
    move-object p1, v0

    .line 141
    move-wide v3, v5

    .line 142
    :cond_9
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 143
    .line 144
    .line 145
    move-result v0

    .line 146
    if-nez v0, :cond_8

    .line 147
    .line 148
    goto :goto_4

    .line 149
    :goto_5
    check-cast v0, Lcom/android/billingclient/api/e$b;

    .line 150
    .line 151
    if-eqz v0, :cond_a

    .line 152
    .line 153
    new-instance p0, Lkotlin/Pair;

    .line 154
    .line 155
    invoke-direct {p0, v2, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {v1, p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 159
    .line 160
    .line 161
    move-result-object p0

    .line 162
    return-object p0

    .line 163
    :cond_a
    const-string v3, "PricingPhase not found"

    .line 164
    .line 165
    new-instance v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseError;

    .line 166
    .line 167
    const/4 v6, 0x6

    .line 168
    const/4 v7, 0x0

    .line 169
    const/4 v4, 0x0

    .line 170
    const/4 v5, 0x0

    .line 171
    invoke-direct/range {v2 .. v7}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseError;-><init>(Ljava/lang/String;Lcom/apple/mediaservices/amskit/AMSErrorCode;Ljava/lang/Throwable;ILkotlin/jvm/internal/g;)V

    .line 172
    .line 173
    .line 174
    throw v2

    .line 175
    :cond_b
    new-instance p0, Ljava/lang/StringBuilder;

    .line 176
    .line 177
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 178
    .line 179
    .line 180
    const-string v0, "subscriptionOfferDetails not found with tag="

    .line 181
    .line 182
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 183
    .line 184
    .line 185
    if-nez p1, :cond_c

    .line 186
    .line 187
    const-string p1, "null"

    .line 188
    .line 189
    goto :goto_6

    .line 190
    :cond_c
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/purchase/google/OfferTag;->toString-impl(Ljava/lang/String;)Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object p1

    .line 194
    :goto_6
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 195
    .line 196
    .line 197
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object p0

    .line 201
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v3

    .line 205
    new-instance v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseError;

    .line 206
    .line 207
    const/4 v6, 0x6

    .line 208
    const/4 v7, 0x0

    .line 209
    const/4 v4, 0x0

    .line 210
    const/4 v5, 0x0

    .line 211
    invoke-direct/range {v2 .. v7}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseError;-><init>(Ljava/lang/String;Lcom/apple/mediaservices/amskit/AMSErrorCode;Ljava/lang/Throwable;ILkotlin/jvm/internal/g;)V

    .line 212
    .line 213
    .line 214
    throw v2
    :try_end_0
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 215
    :goto_7
    new-instance v2, Lcom/apple/mediaservices/amskit/AMSException;

    .line 216
    .line 217
    sget-object v3, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->jniError:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 218
    .line 219
    sget-object v4, Lcom/apple/mediaservices/amskit/AMSException$Category;->Jni:Lcom/apple/mediaservices/amskit/AMSException$Category;

    .line 220
    .line 221
    const/4 v6, 0x0

    .line 222
    const/4 v8, 0x0

    .line 223
    const-string v5, "unknown jni error"

    .line 224
    .line 225
    const/16 v9, 0x28

    .line 226
    .line 227
    const/4 v10, 0x0

    .line 228
    invoke-direct/range {v2 .. v10}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 229
    .line 230
    .line 231
    invoke-virtual {v1, v2}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 232
    .line 233
    .line 234
    move-result-object p0

    .line 235
    goto :goto_9

    .line 236
    :goto_8
    invoke-virtual {v1, p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 237
    .line 238
    .line 239
    move-result-object p0

    .line 240
    :goto_9
    return-object p0
.end method

.method private static final requireOrPurchaseError(ZLoi/a;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Loi/a<",
            "+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseError;

    .line 5
    .line 6
    invoke-interface {p1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    const/4 v4, 0x6

    .line 15
    const/4 v5, 0x0

    .line 16
    const/4 v2, 0x0

    .line 17
    const/4 v3, 0x0

    .line 18
    invoke-direct/range {v0 .. v5}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseError;-><init>(Ljava/lang/String;Lcom/apple/mediaservices/amskit/AMSErrorCode;Ljava/lang/Throwable;ILkotlin/jvm/internal/g;)V

    .line 19
    .line 20
    .line 21
    throw v0
.end method

.method private static final requireSuccessfulBillingResult(Lcom/android/billingclient/api/d;Ljava/lang/String;)V
    .locals 10

    .line 1
    iget v0, p0, Lcom/android/billingclient/api/d;->a:I

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    new-instance v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseError;

    .line 9
    .line 10
    const/16 v7, 0xc

    .line 11
    .line 12
    const/4 v8, 0x0

    .line 13
    const/4 v5, 0x0

    .line 14
    const/4 v6, 0x0

    .line 15
    move-object v3, p0

    .line 16
    move-object v4, p1

    .line 17
    invoke-direct/range {v2 .. v8}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseError;-><init>(Lcom/android/billingclient/api/d;Ljava/lang/String;Lcom/apple/mediaservices/amskit/AMSErrorCode;Ljava/lang/Throwable;ILkotlin/jvm/internal/g;)V

    .line 18
    .line 19
    .line 20
    throw v2

    .line 21
    :cond_0
    move-object v3, p0

    .line 22
    move-object v4, p1

    .line 23
    new-instance p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseError;

    .line 24
    .line 25
    sget-object v6, Lcom/apple/mediaservices/amskit/AMSErrorCode$Generic;->UserCancelled:Lcom/apple/mediaservices/amskit/AMSErrorCode$Generic;

    .line 26
    .line 27
    const/16 v8, 0x8

    .line 28
    .line 29
    const/4 v9, 0x0

    .line 30
    const/4 v7, 0x0

    .line 31
    move-object v5, v4

    .line 32
    move-object v4, v3

    .line 33
    move-object v3, p0

    .line 34
    invoke-direct/range {v3 .. v9}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseError;-><init>(Lcom/android/billingclient/api/d;Ljava/lang/String;Lcom/apple/mediaservices/amskit/AMSErrorCode;Ljava/lang/Throwable;ILkotlin/jvm/internal/g;)V

    .line 35
    .line 36
    .line 37
    throw v3

    .line 38
    :cond_1
    return-void
.end method

.method private static final resumeWithBillingErrorCheck(LNj/j;Lcom/android/billingclient/api/d;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LNj/j<",
            "-TT;>;",
            "Lcom/android/billingclient/api/d;",
            "Ljava/lang/String;",
            "TT;)V"
        }
    .end annotation

    .line 1
    iget v0, p1, Lcom/android/billingclient/api/d;->a:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    if-eqz p3, :cond_0

    .line 6
    .line 7
    invoke-interface {p0, p3}, Lkotlin/coroutines/Continuation;->resumeWith(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    const/4 v1, 0x1

    .line 12
    if-ne v0, v1, :cond_1

    .line 13
    .line 14
    new-instance v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseError;

    .line 15
    .line 16
    sget-object v5, Lcom/apple/mediaservices/amskit/AMSErrorCode$Generic;->UserCancelled:Lcom/apple/mediaservices/amskit/AMSErrorCode$Generic;

    .line 17
    .line 18
    const/4 v8, 0x0

    .line 19
    const/4 v6, 0x0

    .line 20
    const/16 v7, 0x8

    .line 21
    .line 22
    move-object v3, p1

    .line 23
    move-object v4, p2

    .line 24
    invoke-direct/range {v2 .. v8}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseError;-><init>(Lcom/android/billingclient/api/d;Ljava/lang/String;Lcom/apple/mediaservices/amskit/AMSErrorCode;Ljava/lang/Throwable;ILkotlin/jvm/internal/g;)V

    .line 25
    .line 26
    .line 27
    invoke-static {v2}, Lai/r;->a(Ljava/lang/Throwable;)Lai/q$a;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-interface {p0, p1}, Lkotlin/coroutines/Continuation;->resumeWith(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_1
    move-object v1, p1

    .line 36
    move-object v2, p2

    .line 37
    if-nez p3, :cond_2

    .line 38
    .line 39
    new-instance v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseError;

    .line 40
    .line 41
    const-string p1, " succeeded but returned null"

    .line 42
    .line 43
    invoke-static {v2, p1}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    const/4 v3, 0x0

    .line 48
    const/4 v4, 0x0

    .line 49
    const/16 v5, 0xc

    .line 50
    .line 51
    const/4 v6, 0x0

    .line 52
    invoke-direct/range {v0 .. v6}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseError;-><init>(Lcom/android/billingclient/api/d;Ljava/lang/String;Lcom/apple/mediaservices/amskit/AMSErrorCode;Ljava/lang/Throwable;ILkotlin/jvm/internal/g;)V

    .line 53
    .line 54
    .line 55
    invoke-static {v0}, Lai/r;->a(Ljava/lang/Throwable;)Lai/q$a;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-interface {p0, p1}, Lkotlin/coroutines/Continuation;->resumeWith(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    return-void

    .line 63
    :cond_2
    new-instance v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseError;

    .line 64
    .line 65
    const/4 v3, 0x0

    .line 66
    const/4 v4, 0x0

    .line 67
    const/16 v5, 0xc

    .line 68
    .line 69
    const/4 v6, 0x0

    .line 70
    invoke-direct/range {v0 .. v6}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseError;-><init>(Lcom/android/billingclient/api/d;Ljava/lang/String;Lcom/apple/mediaservices/amskit/AMSErrorCode;Ljava/lang/Throwable;ILkotlin/jvm/internal/g;)V

    .line 71
    .line 72
    .line 73
    invoke-static {v0}, Lai/r;->a(Ljava/lang/Throwable;)Lai/q$a;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    invoke-interface {p0, p1}, Lkotlin/coroutines/Continuation;->resumeWith(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    return-void
.end method
