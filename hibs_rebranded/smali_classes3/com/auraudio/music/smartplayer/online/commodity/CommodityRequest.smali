.class public Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest$CommodityInterface;
    }
.end annotation


# static fields
.field private static final ADD_BILL_URI:Ljava/lang/String;

.field private static final ADD_BILL_URI_V3:Ljava/lang/String;

.field private static final BASE_URI:Ljava/lang/String;

.field public static final BILL_STATUS_TYPE:I = 0x7

.field private static final BILL_STATUS_URI:Ljava/lang/String;

.field private static final COMMODITYLIST_INFO_URI:Ljava/lang/String;

.field private static final COMMODITYLIST_URI:Ljava/lang/String;

.field public static final CREATE_PURCHASEORDER_TYPE:I = 0x2

.field public static final GET_COMMODITYLIST_INFO_TYPE:I = 0x1

.field public static final GET_COMMODITYLIST_TYPE:I = 0x0

.field public static final GET_PAYQRCODE_TYPE:I = 0x3

.field private static final GET_PAYQRCODE_URI:Ljava/lang/String;

.field public static final PAY_RESULT_TYPE:I = 0x6

.field private static final PAY_RESULT_URI:Ljava/lang/String;

.field public static final QUERY_BILLS_TYPE:I = 0x4

.field private static final QUERY_BILLS_URI:Ljava/lang/String;

.field public static final QUERY_BILL_COMMODITY_INFO_TYPE:I = 0x5

.field private static final QUERY_BILL_COMMODITY_INFO_URI:Ljava/lang/String;

.field private static final logger:Lorg/apache/log4j/Logger;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const-string v0, "CommodityRequest"

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/String;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    new-instance v0, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-static {}, Lcom/auraudio/music/smartplayer/DebugConfig;->payServerUrl()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const-string v1, "/app/"

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    sput-object v0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest;->BASE_URI:Ljava/lang/String;

    .line 31
    .line 32
    new-instance v1, Ljava/lang/StringBuilder;

    .line 33
    .line 34
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string v2, "commodity/findHibyCommodityList?commodityInfo=%s"

    .line 41
    .line 42
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    sput-object v1, Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest;->COMMODITYLIST_URI:Ljava/lang/String;

    .line 50
    .line 51
    new-instance v1, Ljava/lang/StringBuilder;

    .line 52
    .line 53
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    const-string v2, "commodity/findHibyCommodity?id=%s"

    .line 60
    .line 61
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    sput-object v1, Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest;->COMMODITYLIST_INFO_URI:Ljava/lang/String;

    .line 69
    .line 70
    new-instance v1, Ljava/lang/StringBuilder;

    .line 71
    .line 72
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    const-string v2, "bill/addBill?bill=%s"

    .line 79
    .line 80
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    sput-object v1, Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest;->ADD_BILL_URI:Ljava/lang/String;

    .line 88
    .line 89
    new-instance v1, Ljava/lang/StringBuilder;

    .line 90
    .line 91
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    const-string v2, "bill/addBill2?bill=%s"

    .line 98
    .line 99
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    sput-object v1, Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest;->ADD_BILL_URI_V3:Ljava/lang/String;

    .line 107
    .line 108
    new-instance v1, Ljava/lang/StringBuilder;

    .line 109
    .line 110
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 111
    .line 112
    .line 113
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    const-string v2, "bill/payBill?payInfo=%s"

    .line 117
    .line 118
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    sput-object v1, Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest;->GET_PAYQRCODE_URI:Ljava/lang/String;

    .line 126
    .line 127
    new-instance v1, Ljava/lang/StringBuilder;

    .line 128
    .line 129
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    const-string v2, "bill/findBills?pageCondition=%s"

    .line 136
    .line 137
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v1

    .line 144
    sput-object v1, Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest;->QUERY_BILLS_URI:Ljava/lang/String;

    .line 145
    .line 146
    new-instance v1, Ljava/lang/StringBuilder;

    .line 147
    .line 148
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 149
    .line 150
    .line 151
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 152
    .line 153
    .line 154
    const-string v2, "bill/findBillDetail?detailInfo=%s"

    .line 155
    .line 156
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 157
    .line 158
    .line 159
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v1

    .line 163
    sput-object v1, Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest;->QUERY_BILL_COMMODITY_INFO_URI:Ljava/lang/String;

    .line 164
    .line 165
    new-instance v1, Ljava/lang/StringBuilder;

    .line 166
    .line 167
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 168
    .line 169
    .line 170
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 171
    .line 172
    .line 173
    const-string v2, "task/findTempTask?bill_no=%s"

    .line 174
    .line 175
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 176
    .line 177
    .line 178
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object v1

    .line 182
    sput-object v1, Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest;->PAY_RESULT_URI:Ljava/lang/String;

    .line 183
    .line 184
    new-instance v1, Ljava/lang/StringBuilder;

    .line 185
    .line 186
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 187
    .line 188
    .line 189
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 190
    .line 191
    .line 192
    const-string v0, "/bill/findBill?id=%s"

    .line 193
    .line 194
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 195
    .line 196
    .line 197
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object v0

    .line 201
    sput-object v0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest;->BILL_STATUS_URI:Ljava/lang/String;

    .line 202
    .line 203
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$000()Lorg/apache/log4j/Logger;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    return-object v0
.end method

.method public static createPurchaseOrder(Lcom/auraudio/music/smartplayer/online/commodity/BillInfo;Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest$CommodityInterface;)V
    .locals 0
    # PAY-PROTECT-NEUTRALIZED: intentionally inert
    return-void
.end method

.method public static getCommodityInfo(Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest$CommodityInterface;)V
    .locals 0
    # PAY-PROTECT-NEUTRALIZED: intentionally inert
    return-void
.end method

.method public static getCommodityList(Lcom/auraudio/music/smartplayer/online/commodity/CommodityInfo;Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest$CommodityInterface;)V
    .locals 0
    # PAY-PROTECT-NEUTRALIZED: intentionally inert
    return-void
.end method

.method public static getPayQRCode(Lcom/auraudio/music/smartplayer/online/commodity/PayInfo;Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest$CommodityInterface;)V
    .locals 0
    # PAY-PROTECT-NEUTRALIZED: intentionally inert
    return-void
.end method

.method public static getPayQRCodeUri(Lcom/auraudio/music/smartplayer/online/commodity/PayInfo;Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest$CommodityInterface;)Ljava/lang/String;
    .locals 1
    # PAY-PROTECT-NEUTRALIZED: no QR payment endpoint
    const-string v0, ""
    return-object v0
.end method

.method public static getPayResult(Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest$CommodityInterface;)V
    .locals 0
    # PAY-PROTECT-NEUTRALIZED: intentionally inert
    return-void
.end method

.method public static getbillStatus(Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest$CommodityInterface;)V
    .locals 0
    # PAY-PROTECT-NEUTRALIZED: intentionally inert
    return-void
.end method

.method public static querybillcommodityInfo(Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest$CommodityInterface;)V
    .locals 8

    .line 1
    new-instance v0, Lorg/json/JSONObject;

    .line 2
    .line 3
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 4
    .line 5
    .line 6
    :try_start_0
    const-string v1, "bid"

    .line 7
    .line 8
    invoke-virtual {v0, v1, p0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 9
    .line 10
    .line 11
    const-string p0, "pagerNumber"

    .line 12
    .line 13
    invoke-virtual {v0, p0, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :catch_0
    move-exception p0

    .line 18
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 19
    .line 20
    .line 21
    :goto_0
    :try_start_1
    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    const-string p1, "UTF-8"

    .line 26
    .line 27
    invoke-static {p0, p1}, Ljava/net/URLEncoder;->encode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p0
    :try_end_1
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_1 .. :try_end_1} :catch_1

    .line 31
    goto :goto_1

    .line 32
    :catch_1
    move-exception p0

    .line 33
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 34
    .line 35
    .line 36
    const-string p0, ""

    .line 37
    .line 38
    :goto_1
    sget-object p1, Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest;->QUERY_BILL_COMMODITY_INFO_URI:Ljava/lang/String;

    .line 39
    .line 40
    const/4 v0, 0x1

    .line 41
    new-array v0, v0, [Ljava/lang/Object;

    .line 42
    .line 43
    const/4 v1, 0x0

    .line 44
    aput-object p0, v0, v1

    .line 45
    .line 46
    invoke-static {p1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getRequestQueue()LG2/n;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    new-instance p1, LH2/m;

    .line 59
    .line 60
    new-instance v6, Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest$15;

    .line 61
    .line 62
    invoke-direct {v6, p2}, Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest$15;-><init>(Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest$CommodityInterface;)V

    .line 63
    .line 64
    .line 65
    new-instance v7, Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest$16;

    .line 66
    .line 67
    invoke-direct {v7, p2}, Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest$16;-><init>(Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest$CommodityInterface;)V

    .line 68
    .line 69
    .line 70
    const/4 v3, 0x0

    .line 71
    const/4 v5, 0x0

    .line 72
    move-object v2, p1

    .line 73
    invoke-direct/range {v2 .. v7}, LH2/m;-><init>(ILjava/lang/String;Lorg/json/JSONObject;LG2/o$b;LG2/o$a;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p0, p1}, LG2/n;->a(LG2/m;)LG2/m;

    .line 77
    .line 78
    .line 79
    return-void
.end method

.method public static querybillsInfo(Lcom/auraudio/music/smartplayer/online/commodity/CriteriaInfo;Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest$CommodityInterface;)V
    .locals 9

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_0

    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/commodity/CriteriaInfo;->toString()Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    :try_start_0
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/commodity/CriteriaInfo;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    const-string v1, "UTF-8"

    .line 19
    .line 20
    invoke-static {p0, v1}, Ljava/net/URLEncoder;->encode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p0
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 24
    goto :goto_0

    .line 25
    :catch_0
    move-exception p0

    .line 26
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 27
    .line 28
    .line 29
    const-string p0, ""

    .line 30
    .line 31
    :goto_0
    sget-object v1, Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest;->QUERY_BILLS_URI:Ljava/lang/String;

    .line 32
    .line 33
    const/4 v2, 0x1

    .line 34
    new-array v2, v2, [Ljava/lang/Object;

    .line 35
    .line 36
    aput-object p0, v2, v0

    .line 37
    .line 38
    invoke-static {v1, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v5

    .line 42
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getRequestQueue()LG2/n;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    new-instance v0, LH2/m;

    .line 51
    .line 52
    new-instance v7, Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest$13;

    .line 53
    .line 54
    invoke-direct {v7, p1}, Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest$13;-><init>(Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest$CommodityInterface;)V

    .line 55
    .line 56
    .line 57
    new-instance v8, Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest$14;

    .line 58
    .line 59
    invoke-direct {v8, p1}, Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest$14;-><init>(Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest$CommodityInterface;)V

    .line 60
    .line 61
    .line 62
    const/4 v4, 0x0

    .line 63
    const/4 v6, 0x0

    .line 64
    move-object v3, v0

    .line 65
    invoke-direct/range {v3 .. v8}, LH2/m;-><init>(ILjava/lang/String;Lorg/json/JSONObject;LG2/o$b;LG2/o$a;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0, v0}, LG2/n;->a(LG2/m;)LG2/m;

    .line 69
    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_0
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    sget p1, Lcom/auraudio/music/smartplayer/R$string;->err_incalid_param:I

    .line 77
    .line 78
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    invoke-static {p0, p1, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    invoke-virtual {p0}, Landroid/widget/Toast;->show()V

    .line 87
    .line 88
    .line 89
    :goto_1
    return-void
.end method
