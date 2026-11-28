.class public final Lcom/apple/android/music/utils/O0;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/utils/O0$a;,
        Lcom/apple/android/music/utils/O0$b;
    }
.end annotation


# direct methods
.method public static a(J)I
    .locals 6

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    sget-object v2, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 6
    .line 7
    const-wide/16 v3, 0x1

    .line 8
    .line 9
    sget-object v5, Ljava/util/concurrent/TimeUnit;->DAYS:Ljava/util/concurrent/TimeUnit;

    .line 10
    .line 11
    invoke-virtual {v2, v3, v4, v5}, Ljava/util/concurrent/TimeUnit;->convert(JLjava/util/concurrent/TimeUnit;)J

    .line 12
    .line 13
    .line 14
    move-result-wide v2

    .line 15
    long-to-double v2, v2

    .line 16
    cmp-long v4, p0, v0

    .line 17
    .line 18
    if-lez v4, :cond_0

    .line 19
    .line 20
    sub-long/2addr p0, v0

    .line 21
    long-to-double p0, p0

    .line 22
    div-double/2addr p0, v2

    .line 23
    invoke-static {p0, p1}, Ljava/lang/Math;->round(D)J

    .line 24
    .line 25
    .line 26
    move-result-wide p0

    .line 27
    :goto_0
    long-to-int p0, p0

    .line 28
    return p0

    .line 29
    :cond_0
    sub-long/2addr v0, p0

    .line 30
    long-to-double p0, v0

    .line 31
    div-double/2addr p0, v2

    .line 32
    invoke-static {p0, p1}, Ljava/lang/Math;->round(D)J

    .line 33
    .line 34
    .line 35
    move-result-wide p0

    .line 36
    goto :goto_0
.end method

.method public static b(Ljava/lang/String;)Lcom/apple/android/music/utils/O0$a;
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    new-instance v1, Lcom/apple/android/music/utils/O0$a;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    const-wide/16 v2, 0x0

    .line 11
    .line 12
    iput-wide v2, v1, Lcom/apple/android/music/utils/O0$a;->a:J

    .line 13
    .line 14
    iput-wide v2, v1, Lcom/apple/android/music/utils/O0$a;->b:J

    .line 15
    .line 16
    iput-wide v2, v1, Lcom/apple/android/music/utils/O0$a;->c:J

    .line 17
    .line 18
    iput-wide v2, v1, Lcom/apple/android/music/utils/O0$a;->d:J

    .line 19
    .line 20
    const-string v2, "P(?:([0-9]+)Y)?(?:([0-9]+)M)?(?:([0-9]+)W)?(?:([0-9]+)D)?"

    .line 21
    .line 22
    const/4 v3, 0x2

    .line 23
    invoke-static {v2, v3}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-virtual {v2, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-virtual {p0}, Ljava/util/regex/Matcher;->matches()Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-eqz v2, :cond_5

    .line 36
    .line 37
    const/4 v0, 0x1

    .line 38
    invoke-virtual {p0, v0}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    if-eqz v2, :cond_1

    .line 43
    .line 44
    invoke-virtual {p0, v0}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-static {v0}, Ljava/lang/Long;->valueOf(Ljava/lang/String;)Ljava/lang/Long;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 53
    .line 54
    .line 55
    move-result-wide v4

    .line 56
    iput-wide v4, v1, Lcom/apple/android/music/utils/O0$a;->a:J

    .line 57
    .line 58
    :cond_1
    invoke-virtual {p0, v3}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    if-eqz v0, :cond_2

    .line 63
    .line 64
    invoke-virtual {p0, v3}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-static {v0}, Ljava/lang/Long;->valueOf(Ljava/lang/String;)Ljava/lang/Long;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 73
    .line 74
    .line 75
    move-result-wide v2

    .line 76
    iput-wide v2, v1, Lcom/apple/android/music/utils/O0$a;->b:J

    .line 77
    .line 78
    :cond_2
    const/4 v0, 0x3

    .line 79
    invoke-virtual {p0, v0}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    if-eqz v2, :cond_3

    .line 84
    .line 85
    invoke-virtual {p0, v0}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-static {v0}, Ljava/lang/Long;->valueOf(Ljava/lang/String;)Ljava/lang/Long;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 94
    .line 95
    .line 96
    move-result-wide v2

    .line 97
    iput-wide v2, v1, Lcom/apple/android/music/utils/O0$a;->c:J

    .line 98
    .line 99
    :cond_3
    const/4 v0, 0x4

    .line 100
    invoke-virtual {p0, v0}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    if-eqz v2, :cond_4

    .line 105
    .line 106
    invoke-virtual {p0, v0}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    invoke-static {p0}, Ljava/lang/Long;->valueOf(Ljava/lang/String;)Ljava/lang/Long;

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 115
    .line 116
    .line 117
    move-result-wide v2

    .line 118
    iput-wide v2, v1, Lcom/apple/android/music/utils/O0$a;->d:J

    .line 119
    .line 120
    :cond_4
    return-object v1

    .line 121
    :cond_5
    return-object v0
.end method

.method public static c(Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;)Ljava/lang/String;
    .locals 7

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->isEligibleForTrialCancellation()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const-string v0, "Finance.Subscriptions.HardCancelSubscriptionDetail"

    .line 8
    .line 9
    goto/16 :goto_1

    .line 10
    .line 11
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getLatestPlan()Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;->getTrialPeriod()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    const/4 v2, 0x0

    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;->getTrialOfferPeriod()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    if-eqz v1, :cond_1

    .line 27
    .line 28
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;->getTrialPeriod()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;->getTrialOfferPeriod()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    goto :goto_0

    .line 41
    :cond_1
    move v1, v2

    .line 42
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getLatestPlan()Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    if-eqz v3, :cond_2

    .line 47
    .line 48
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getLatestPlan()Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    invoke-virtual {v3}, Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;->getTrialOfferPeriod()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    if-eqz v3, :cond_2

    .line 57
    .line 58
    if-nez v1, :cond_2

    .line 59
    .line 60
    const/4 v2, 0x1

    .line 61
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->isInFreeTrialPeriod()Z

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    if-eqz v3, :cond_4

    .line 66
    .line 67
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;->isDiscounted()Z

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    if-eqz v0, :cond_3

    .line 72
    .line 73
    const-string v0, "Finance.Subscriptions.CancelSubscriptionDetail.FreePromotion"

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_3
    const-string v0, "Finance.Subscriptions.CancelSubscriptionDetail.FreeTrial"

    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_4
    if-eqz v2, :cond_6

    .line 80
    .line 81
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;->isDiscounted()Z

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    if-eqz v0, :cond_5

    .line 86
    .line 87
    const-string v0, "Finance.Subscriptions.CancelSubscriptionDetail.PeriodicallyPaidDiscount"

    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_5
    const-string v0, "Finance.Subscriptions.CancelSubscriptionDetail.PeriodicallyPaidTrial"

    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_6
    if-eqz v1, :cond_8

    .line 94
    .line 95
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;->isDiscounted()Z

    .line 96
    .line 97
    .line 98
    move-result v0

    .line 99
    if-eqz v0, :cond_7

    .line 100
    .line 101
    const-string v0, "Finance.Subscriptions.CancelSubscriptionDetail.PaidDiscount"

    .line 102
    .line 103
    goto :goto_1

    .line 104
    :cond_7
    const-string v0, "Finance.Subscriptions.CancelSubscriptionDetail.PaidTrial"

    .line 105
    .line 106
    goto :goto_1

    .line 107
    :cond_8
    const-string v0, "Finance.Subscriptions.CancelSubscriptionDetail"

    .line 108
    .line 109
    :goto_1
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getLatestPlan()Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    if-eqz v1, :cond_b

    .line 114
    .line 115
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getNextPlan()Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    if-eqz v1, :cond_b

    .line 120
    .line 121
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->isInFreeTrialPeriod()Z

    .line 122
    .line 123
    .line 124
    move-result v1

    .line 125
    if-nez v1, :cond_a

    .line 126
    .line 127
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getLatestPlan()Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;

    .line 128
    .line 129
    .line 130
    move-result-object v1

    .line 131
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;->getTrialPeriod()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v1

    .line 135
    if-eqz v1, :cond_9

    .line 136
    .line 137
    goto :goto_2

    .line 138
    :cond_9
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getLatestPlan()Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;

    .line 139
    .line 140
    .line 141
    move-result-object v1

    .line 142
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;->getPaidPrice()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v1

    .line 146
    goto :goto_3

    .line 147
    :cond_a
    :goto_2
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getNextPlan()Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;

    .line 148
    .line 149
    .line 150
    move-result-object v1

    .line 151
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;->getAgreedToPrice()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v1

    .line 155
    goto :goto_3

    .line 156
    :cond_b
    const-string v1, ""

    .line 157
    .line 158
    :goto_3
    new-instance v2, Ljava/util/HashMap;

    .line 159
    .line 160
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 161
    .line 162
    .line 163
    const-string v3, "date"

    .line 164
    .line 165
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getExpirationDateValue()Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v4

    .line 169
    invoke-virtual {v2, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    const-string v3, "price"

    .line 173
    .line 174
    invoke-virtual {v2, v3, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getDayBefore()Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v1

    .line 181
    if-eqz v1, :cond_c

    .line 182
    .line 183
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getDayBefore()Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object p0

    .line 187
    goto :goto_4

    .line 188
    :cond_c
    const-wide/32 v3, 0x5265c00

    .line 189
    .line 190
    .line 191
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getExpirationTimestamp()J

    .line 192
    .line 193
    .line 194
    move-result-wide v5

    .line 195
    sub-long/2addr v5, v3

    .line 196
    const/4 p0, 0x2

    .line 197
    invoke-static {p0}, Ljava/text/DateFormat;->getDateInstance(I)Ljava/text/DateFormat;

    .line 198
    .line 199
    .line 200
    move-result-object p0

    .line 201
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 202
    .line 203
    .line 204
    move-result-object v1

    .line 205
    invoke-virtual {p0, v1}, Ljava/text/Format;->format(Ljava/lang/Object;)Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object p0

    .line 209
    :goto_4
    const-string v1, "dateMinusOne"

    .line 210
    .line 211
    invoke-virtual {v2, v1, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 212
    .line 213
    .line 214
    invoke-static {v0, v2}, Lcom/apple/android/music/utils/I0;->f(Ljava/lang/String;Ljava/util/HashMap;)Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object p0

    .line 218
    return-object p0
.end method
