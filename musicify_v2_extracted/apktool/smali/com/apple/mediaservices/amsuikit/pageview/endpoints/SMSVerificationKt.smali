.class public final Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$WhenMappings;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0001\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0000\u001aF\u0010\u0002\u001a\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0008\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\n2\n\u0008\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0081@\u00a2\u0006\u0002\u0010\u000c\u001aF\u0010\r\u001a\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0008\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\n2\n\u0008\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0081@\u00a2\u0006\u0002\u0010\u000c\u001a*\u0010\u000e\u001a\u00020\u000f*\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH\u0081@\u00a2\u0006\u0002\u0010\u0011\u001a*\u0010\u0012\u001a\u00020\u000f*\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH\u0081@\u00a2\u0006\u0002\u0010\u0011\u001a\u0012\u0010\u0013\u001a\u00020\u00142\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u0002\u001a\u0018\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0008\u001a\u00020\u0001H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0019"
    }
    d2 = {
        "TAG",
        "",
        "sendSMS",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;",
        "msisdn",
        "productCode",
        "carrier",
        "carrierName",
        "handlerFactory",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;",
        "sessionId",
        "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "sendSMSInternal",
        "verifySMS",
        "",
        "otp",
        "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Ljava/lang/String;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "verifySMSInternal",
        "handleErrorMessageFromApi",
        "",
        "errorMessageKey",
        "handleSubCodeErrorFromApi",
        "subCode",
        "",
        "AMSUIKit_release"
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
.field private static final TAG:Ljava/lang/String; = "SMSVerification"


# direct methods
.method private static final handleErrorMessageFromApi(Ljava/lang/String;)Ljava/lang/Void;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;
        }
    .end annotation

    .line 1
    if-eqz p0, :cond_4

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    sparse-switch v0, :sswitch_data_0

    .line 8
    .line 9
    .line 10
    goto/16 :goto_0

    .line 11
    .line 12
    :sswitch_0
    const-string v0, "SendSmsInvalidSessionKey"

    .line 13
    .line 14
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    if-nez p0, :cond_2

    .line 19
    .line 20
    goto/16 :goto_0

    .line 21
    .line 22
    :sswitch_1
    const-string v0, "SmsVerificationInvalidSessionKey"

    .line 23
    .line 24
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    if-nez p0, :cond_2

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :sswitch_2
    const-string v0, "SmsVerifyAttemptExceedsLimitKey"

    .line 32
    .line 33
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    if-nez p0, :cond_1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :sswitch_3
    const-string v0, "SmsSendingTooFrequentKey"

    .line 41
    .line 42
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result p0

    .line 46
    if-nez p0, :cond_0

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;

    .line 50
    .line 51
    sget-object v1, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;->SendingTooFrequent:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;

    .line 52
    .line 53
    const/16 v5, 0xe

    .line 54
    .line 55
    const/4 v6, 0x0

    .line 56
    const/4 v2, 0x0

    .line 57
    const/4 v3, 0x0

    .line 58
    const/4 v4, 0x0

    .line 59
    invoke-direct/range {v0 .. v6}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;ILkotlin/jvm/internal/g;)V

    .line 60
    .line 61
    .line 62
    throw v0

    .line 63
    :sswitch_4
    const-string v0, "SmsSendingAttemptExceedsLimitKey"

    .line 64
    .line 65
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result p0

    .line 69
    if-eqz p0, :cond_4

    .line 70
    .line 71
    :cond_1
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;

    .line 72
    .line 73
    sget-object v1, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;->MaxAttemptExceed:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;

    .line 74
    .line 75
    const/16 v5, 0xe

    .line 76
    .line 77
    const/4 v6, 0x0

    .line 78
    const/4 v2, 0x0

    .line 79
    const/4 v3, 0x0

    .line 80
    const/4 v4, 0x0

    .line 81
    invoke-direct/range {v0 .. v6}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;ILkotlin/jvm/internal/g;)V

    .line 82
    .line 83
    .line 84
    throw v0

    .line 85
    :sswitch_5
    const-string v0, "SmsVerificationSessionExpiredKey"

    .line 86
    .line 87
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result p0

    .line 91
    if-nez p0, :cond_2

    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_2
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;

    .line 95
    .line 96
    sget-object v1, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;->SessionExpired:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;

    .line 97
    .line 98
    const/16 v5, 0xe

    .line 99
    .line 100
    const/4 v6, 0x0

    .line 101
    const/4 v2, 0x0

    .line 102
    const/4 v3, 0x0

    .line 103
    const/4 v4, 0x0

    .line 104
    invoke-direct/range {v0 .. v6}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;ILkotlin/jvm/internal/g;)V

    .line 105
    .line 106
    .line 107
    throw v0

    .line 108
    :sswitch_6
    const-string v0, "SmsVerificationFailedKey"

    .line 109
    .line 110
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    move-result p0

    .line 114
    if-nez p0, :cond_3

    .line 115
    .line 116
    goto :goto_0

    .line 117
    :cond_3
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;

    .line 118
    .line 119
    sget-object v1, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;->WrongOtp:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;

    .line 120
    .line 121
    const/16 v5, 0xe

    .line 122
    .line 123
    const/4 v6, 0x0

    .line 124
    const/4 v2, 0x0

    .line 125
    const/4 v3, 0x0

    .line 126
    const/4 v4, 0x0

    .line 127
    invoke-direct/range {v0 .. v6}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;ILkotlin/jvm/internal/g;)V

    .line 128
    .line 129
    .line 130
    throw v0

    .line 131
    :cond_4
    :goto_0
    new-instance v1, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;

    .line 132
    .line 133
    sget-object v2, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;->GeneralError:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;

    .line 134
    .line 135
    const/16 v6, 0xe

    .line 136
    .line 137
    const/4 v7, 0x0

    .line 138
    const/4 v3, 0x0

    .line 139
    const/4 v4, 0x0

    .line 140
    const/4 v5, 0x0

    .line 141
    invoke-direct/range {v1 .. v7}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;ILkotlin/jvm/internal/g;)V

    .line 142
    .line 143
    .line 144
    throw v1

    .line 145
    :sswitch_data_0
    .sparse-switch
        -0x5b8282b2 -> :sswitch_6
        -0x932ef64 -> :sswitch_5
        0xdfd7fb7 -> :sswitch_4
        0x1a0c1cfe -> :sswitch_3
        0x3dded428 -> :sswitch_2
        0x4b7d1dac -> :sswitch_1
        0x63786caf -> :sswitch_0
    .end sparse-switch
.end method

.method private static final handleSubCodeErrorFromApi(ILjava/lang/String;)Ljava/lang/Void;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SubCode;->getEntries()Lhi/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    move-object v2, v1

    .line 20
    check-cast v2, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SubCode;

    .line 21
    .line 22
    invoke-virtual {v2}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SubCode;->getCode()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-ne v2, p0, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const/4 v1, 0x0

    .line 30
    :goto_0
    check-cast v1, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SubCode;

    .line 31
    .line 32
    const/4 p0, -0x1

    .line 33
    if-nez v1, :cond_2

    .line 34
    .line 35
    move v0, p0

    .line 36
    goto :goto_1

    .line 37
    :cond_2
    sget-object v0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$WhenMappings;->$EnumSwitchMapping$0:[I

    .line 38
    .line 39
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    aget v0, v0, v1

    .line 44
    .line 45
    :goto_1
    if-eq v0, p0, :cond_6

    .line 46
    .line 47
    const/4 p0, 0x1

    .line 48
    if-eq v0, p0, :cond_5

    .line 49
    .line 50
    const/4 p0, 0x2

    .line 51
    if-eq v0, p0, :cond_4

    .line 52
    .line 53
    const/4 p0, 0x3

    .line 54
    if-eq v0, p0, :cond_3

    .line 55
    .line 56
    const/4 p0, 0x4

    .line 57
    if-eq v0, p0, :cond_3

    .line 58
    .line 59
    new-instance p0, Lai/n;

    .line 60
    .line 61
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 62
    .line 63
    .line 64
    throw p0

    .line 65
    :cond_3
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;

    .line 66
    .line 67
    sget-object v1, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;->VerificationFailed:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;

    .line 68
    .line 69
    const/16 v5, 0xc

    .line 70
    .line 71
    const/4 v6, 0x0

    .line 72
    const/4 v3, 0x0

    .line 73
    const/4 v4, 0x0

    .line 74
    move-object v2, p1

    .line 75
    invoke-direct/range {v0 .. v6}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;ILkotlin/jvm/internal/g;)V

    .line 76
    .line 77
    .line 78
    throw v0

    .line 79
    :cond_4
    move-object v2, p1

    .line 80
    new-instance v1, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;

    .line 81
    .line 82
    move-object v3, v2

    .line 83
    sget-object v2, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;->ContactApple:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;

    .line 84
    .line 85
    const/16 v6, 0xc

    .line 86
    .line 87
    const/4 v7, 0x0

    .line 88
    const/4 v4, 0x0

    .line 89
    const/4 v5, 0x0

    .line 90
    invoke-direct/range {v1 .. v7}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;ILkotlin/jvm/internal/g;)V

    .line 91
    .line 92
    .line 93
    throw v1

    .line 94
    :cond_5
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 95
    .line 96
    const-string p1, "This should never be the case"

    .line 97
    .line 98
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    throw p0

    .line 102
    :cond_6
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;

    .line 103
    .line 104
    sget-object v1, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;->GeneralError:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;

    .line 105
    .line 106
    const/16 v5, 0xe

    .line 107
    .line 108
    const/4 v6, 0x0

    .line 109
    const/4 v2, 0x0

    .line 110
    const/4 v3, 0x0

    .line 111
    const/4 v4, 0x0

    .line 112
    invoke-direct/range {v0 .. v6}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;ILkotlin/jvm/internal/g;)V

    .line 113
    .line 114
    .line 115
    throw v0
.end method

.method public static final sendSMS(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->getScope$AMSUIKit_release()LNj/G;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, LNj/G;->getCoroutineContext()Lei/e;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$sendSMS$2;

    .line 10
    .line 11
    const/4 v9, 0x0

    .line 12
    move-object v2, p0

    .line 13
    move-object v3, p1

    .line 14
    move-object v4, p2

    .line 15
    move-object v5, p3

    .line 16
    move-object v6, p4

    .line 17
    move-object v7, p5

    .line 18
    move-object/from16 v8, p6

    .line 19
    .line 20
    invoke-direct/range {v1 .. v9}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$sendSMS$2;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 21
    .line 22
    .line 23
    move-object/from16 p0, p7

    .line 24
    .line 25
    invoke-static {v0, v1, p0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    return-object p0
.end method

.method public static synthetic sendSMS$default(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Ljava/lang/String;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;
        }
    .end annotation

    .line 1
    and-int/lit8 v0, p8, 0x20

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 p6, 0x0

    .line 6
    :cond_0
    move-object v0, p0

    .line 7
    move-object v1, p1

    .line 8
    move-object v2, p2

    .line 9
    move-object v3, p3

    .line 10
    move-object v4, p4

    .line 11
    move-object v5, p5

    .line 12
    move-object v6, p6

    .line 13
    move-object v7, p7

    .line 14
    invoke-static/range {v0 .. v7}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt;->sendSMS(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public static final sendSMSInternal(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p7

    .line 2
    .line 3
    instance-of v1, v0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$sendSMSInternal$1;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    move-object v1, v0

    .line 8
    check-cast v1, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$sendSMSInternal$1;

    .line 9
    .line 10
    iget v2, v1, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$sendSMSInternal$1;->label:I

    .line 11
    .line 12
    const/high16 v3, -0x80000000

    .line 13
    .line 14
    and-int v4, v2, v3

    .line 15
    .line 16
    if-eqz v4, :cond_0

    .line 17
    .line 18
    sub-int/2addr v2, v3

    .line 19
    iput v2, v1, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$sendSMSInternal$1;->label:I

    .line 20
    .line 21
    :goto_0
    move-object v6, v1

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    new-instance v1, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$sendSMSInternal$1;

    .line 24
    .line 25
    invoke-direct {v1, v0}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$sendSMSInternal$1;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :goto_1
    iget-object v0, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$sendSMSInternal$1;->result:Ljava/lang/Object;

    .line 30
    .line 31
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 32
    .line 33
    iget v2, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$sendSMSInternal$1;->label:I

    .line 34
    .line 35
    const/4 v9, 0x3

    .line 36
    const/4 v10, 0x2

    .line 37
    const/4 v3, 0x1

    .line 38
    const/4 v11, 0x0

    .line 39
    if-eqz v2, :cond_4

    .line 40
    .line 41
    if-eq v2, v3, :cond_3

    .line 42
    .line 43
    if-eq v2, v10, :cond_2

    .line 44
    .line 45
    if-ne v2, v9, :cond_1

    .line 46
    .line 47
    iget-object v1, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$sendSMSInternal$1;->L$3:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast v1, Ljava/lang/String;

    .line 50
    .line 51
    iget-object v2, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$sendSMSInternal$1;->L$2:Ljava/lang/Object;

    .line 52
    .line 53
    check-cast v2, Ljava/lang/String;

    .line 54
    .line 55
    iget-object v3, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$sendSMSInternal$1;->L$1:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast v3, Ljava/lang/String;

    .line 58
    .line 59
    iget-object v4, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$sendSMSInternal$1;->L$0:Ljava/lang/Object;

    .line 60
    .line 61
    check-cast v4, Ljava/lang/String;

    .line 62
    .line 63
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    goto/16 :goto_6

    .line 67
    .line 68
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 69
    .line 70
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 71
    .line 72
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    throw v0

    .line 76
    :cond_2
    iget-object v2, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$sendSMSInternal$1;->L$6:Ljava/lang/Object;

    .line 77
    .line 78
    check-cast v2, Lcom/apple/mediaservices/amskit/bag/Bag;

    .line 79
    .line 80
    iget-object v3, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$sendSMSInternal$1;->L$5:Ljava/lang/Object;

    .line 81
    .line 82
    check-cast v3, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;

    .line 83
    .line 84
    iget-object v4, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$sendSMSInternal$1;->L$4:Ljava/lang/Object;

    .line 85
    .line 86
    check-cast v4, Ljava/lang/String;

    .line 87
    .line 88
    iget-object v5, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$sendSMSInternal$1;->L$3:Ljava/lang/Object;

    .line 89
    .line 90
    check-cast v5, Ljava/lang/String;

    .line 91
    .line 92
    iget-object v7, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$sendSMSInternal$1;->L$2:Ljava/lang/Object;

    .line 93
    .line 94
    check-cast v7, Ljava/lang/String;

    .line 95
    .line 96
    iget-object v8, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$sendSMSInternal$1;->L$1:Ljava/lang/Object;

    .line 97
    .line 98
    check-cast v8, Ljava/lang/String;

    .line 99
    .line 100
    iget-object v10, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$sendSMSInternal$1;->L$0:Ljava/lang/Object;

    .line 101
    .line 102
    check-cast v10, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    .line 103
    .line 104
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    move-object v15, v4

    .line 108
    move-object v14, v5

    .line 109
    move-object v13, v7

    .line 110
    :goto_2
    move-object v4, v8

    .line 111
    goto/16 :goto_4

    .line 112
    .line 113
    :cond_3
    iget-object v2, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$sendSMSInternal$1;->L$6:Ljava/lang/Object;

    .line 114
    .line 115
    check-cast v2, Ljava/lang/String;

    .line 116
    .line 117
    iget-object v3, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$sendSMSInternal$1;->L$5:Ljava/lang/Object;

    .line 118
    .line 119
    check-cast v3, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;

    .line 120
    .line 121
    iget-object v4, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$sendSMSInternal$1;->L$4:Ljava/lang/Object;

    .line 122
    .line 123
    check-cast v4, Ljava/lang/String;

    .line 124
    .line 125
    iget-object v5, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$sendSMSInternal$1;->L$3:Ljava/lang/Object;

    .line 126
    .line 127
    check-cast v5, Ljava/lang/String;

    .line 128
    .line 129
    iget-object v7, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$sendSMSInternal$1;->L$2:Ljava/lang/Object;

    .line 130
    .line 131
    check-cast v7, Ljava/lang/String;

    .line 132
    .line 133
    iget-object v8, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$sendSMSInternal$1;->L$1:Ljava/lang/Object;

    .line 134
    .line 135
    check-cast v8, Ljava/lang/String;

    .line 136
    .line 137
    iget-object v12, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$sendSMSInternal$1;->L$0:Ljava/lang/Object;

    .line 138
    .line 139
    check-cast v12, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    .line 140
    .line 141
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 142
    .line 143
    .line 144
    move-object v15, v4

    .line 145
    move-object v14, v5

    .line 146
    move-object v13, v7

    .line 147
    goto :goto_3

    .line 148
    :cond_4
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 149
    .line 150
    .line 151
    invoke-virtual/range {p0 .. p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->getBagService$AMSUIKit_release()Lcom/apple/mediaservices/amskit/bag/BagService;

    .line 152
    .line 153
    .line 154
    move-result-object v2

    .line 155
    move-object/from16 v0, p0

    .line 156
    .line 157
    iput-object v0, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$sendSMSInternal$1;->L$0:Ljava/lang/Object;

    .line 158
    .line 159
    move-object/from16 v12, p1

    .line 160
    .line 161
    iput-object v12, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$sendSMSInternal$1;->L$1:Ljava/lang/Object;

    .line 162
    .line 163
    move-object/from16 v13, p2

    .line 164
    .line 165
    iput-object v13, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$sendSMSInternal$1;->L$2:Ljava/lang/Object;

    .line 166
    .line 167
    move-object/from16 v14, p3

    .line 168
    .line 169
    iput-object v14, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$sendSMSInternal$1;->L$3:Ljava/lang/Object;

    .line 170
    .line 171
    move-object/from16 v15, p4

    .line 172
    .line 173
    iput-object v15, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$sendSMSInternal$1;->L$4:Ljava/lang/Object;

    .line 174
    .line 175
    move-object/from16 v4, p5

    .line 176
    .line 177
    iput-object v4, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$sendSMSInternal$1;->L$5:Ljava/lang/Object;

    .line 178
    .line 179
    move-object/from16 v5, p6

    .line 180
    .line 181
    iput-object v5, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$sendSMSInternal$1;->L$6:Ljava/lang/Object;

    .line 182
    .line 183
    iput v3, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$sendSMSInternal$1;->label:I

    .line 184
    .line 185
    const/4 v7, 0x7

    .line 186
    const/4 v8, 0x0

    .line 187
    const/4 v3, 0x0

    .line 188
    const/4 v4, 0x0

    .line 189
    const/4 v5, 0x0

    .line 190
    invoke-static/range {v2 .. v8}, Lcom/apple/mediaservices/amskit/bag/BagService;->createBag$default(Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/bag/BagService$ExpiredDataUsage;Lcom/apple/mediaservices/amskit/bag/BagService$AutoUpdatePolicy;ZLkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    move-result-object v2

    .line 194
    if-ne v2, v1, :cond_5

    .line 195
    .line 196
    goto/16 :goto_5

    .line 197
    .line 198
    :cond_5
    move-object/from16 v3, p5

    .line 199
    .line 200
    move-object v8, v12

    .line 201
    move-object v12, v0

    .line 202
    move-object v0, v2

    .line 203
    move-object/from16 v2, p6

    .line 204
    .line 205
    :goto_3
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 206
    .line 207
    instance-of v4, v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 208
    .line 209
    if-eqz v4, :cond_14

    .line 210
    .line 211
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 212
    .line 213
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    move-result-object v0

    .line 217
    check-cast v0, Lcom/apple/mediaservices/amskit/bag/Bag;

    .line 218
    .line 219
    const-string v4, "sendSMSCode"

    .line 220
    .line 221
    invoke-interface {v0, v4}, Lcom/apple/mediaservices/amskit/bag/Bag;->urlForKey(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 222
    .line 223
    .line 224
    move-result-object v4

    .line 225
    instance-of v5, v4, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 226
    .line 227
    if-eqz v5, :cond_12

    .line 228
    .line 229
    check-cast v4, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 230
    .line 231
    invoke-virtual {v4}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    .line 232
    .line 233
    .line 234
    move-result-object v4

    .line 235
    check-cast v4, Ljava/net/URL;

    .line 236
    .line 237
    invoke-virtual {v12}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->getAmsKit$AMSUIKit_release()Lcom/apple/mediaservices/amskit/AMSKit;

    .line 238
    .line 239
    .line 240
    move-result-object v5

    .line 241
    invoke-virtual {v5}, Lcom/apple/mediaservices/amskit/AMSKit;->getDeviceInfo()Lcom/apple/mediaservices/amskit/device/IDeviceInfo;

    .line 242
    .line 243
    .line 244
    move-result-object v5

    .line 245
    invoke-virtual {v5}, Lcom/apple/mediaservices/amskit/device/IDeviceInfo;->getDeviceId()Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object v5

    .line 249
    invoke-virtual {v4}, Ljava/net/URL;->toExternalForm()Ljava/lang/String;

    .line 250
    .line 251
    .line 252
    move-result-object v4

    .line 253
    const-string v7, "toExternalForm(...)"

    .line 254
    .line 255
    invoke-static {v4, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 256
    .line 257
    .line 258
    invoke-static {v4}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 259
    .line 260
    .line 261
    move-result-object v4

    .line 262
    invoke-virtual {v4}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 263
    .line 264
    .line 265
    move-result-object v4

    .line 266
    const-string v7, "guid"

    .line 267
    .line 268
    invoke-virtual {v4, v7, v5}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 269
    .line 270
    .line 271
    move-result-object v4

    .line 272
    invoke-virtual {v4}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 273
    .line 274
    .line 275
    move-result-object v4

    .line 276
    sget-object v5, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options;->Companion:Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options$Companion;

    .line 277
    .line 278
    new-instance v5, Ljava/net/URL;

    .line 279
    .line 280
    invoke-virtual {v4}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 281
    .line 282
    .line 283
    move-result-object v4

    .line 284
    invoke-direct {v5, v4}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 285
    .line 286
    .line 287
    invoke-virtual {v12}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->getBundleInfo$AMSUIKit_release()Lcom/apple/mediaservices/amskit/AndroidBundleInfo;

    .line 288
    .line 289
    .line 290
    move-result-object v4

    .line 291
    new-instance v7, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;

    .line 292
    .line 293
    invoke-direct {v7, v5, v0, v4}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;-><init>(Ljava/net/URL;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;)V

    .line 294
    .line 295
    .line 296
    sget-object v4, Lgk/c;->d:Lgk/c$a;

    .line 297
    .line 298
    new-instance v5, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SendSMSRequest;

    .line 299
    .line 300
    invoke-direct {v5, v8, v13, v14, v2}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SendSMSRequest;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 301
    .line 302
    .line 303
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 304
    .line 305
    .line 306
    sget-object v2, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SendSMSRequest;->Companion:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SendSMSRequest$Companion;

    .line 307
    .line 308
    invoke-virtual {v2}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SendSMSRequest$Companion;->serializer()Lbk/c;

    .line 309
    .line 310
    .line 311
    move-result-object v2

    .line 312
    invoke-virtual {v4, v2, v5}, Lgk/c;->d(Lbk/c;Ljava/lang/Object;)Ljava/lang/String;

    .line 313
    .line 314
    .line 315
    move-result-object v2

    .line 316
    sget-object v4, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;->Post:Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;

    .line 317
    .line 318
    invoke-virtual {v7, v4}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;->setMethod(Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;)V

    .line 319
    .line 320
    .line 321
    new-instance v4, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Raw;

    .line 322
    .line 323
    const-string v5, "application/json"

    .line 324
    .line 325
    invoke-direct {v4, v5}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Raw;-><init>(Ljava/lang/String;)V

    .line 326
    .line 327
    .line 328
    invoke-virtual {v7, v2, v4}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;->withBody(Ljava/lang/String;Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$StringEncoding;)V

    .line 329
    .line 330
    .line 331
    invoke-virtual {v12}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->getAccount$AMSUIKit_release()Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 332
    .line 333
    .line 334
    move-result-object v2

    .line 335
    invoke-virtual {v7, v2}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;->setAccount(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;)V

    .line 336
    .line 337
    .line 338
    invoke-virtual {v7}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;->build()Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options;

    .line 339
    .line 340
    .line 341
    move-result-object v2

    .line 342
    sget-object v4, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask;->INSTANCE:Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask;

    .line 343
    .line 344
    invoke-virtual {v12}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->getAmsKit$AMSUIKit_release()Lcom/apple/mediaservices/amskit/AMSKit;

    .line 345
    .line 346
    .line 347
    move-result-object v5

    .line 348
    iput-object v12, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$sendSMSInternal$1;->L$0:Ljava/lang/Object;

    .line 349
    .line 350
    iput-object v8, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$sendSMSInternal$1;->L$1:Ljava/lang/Object;

    .line 351
    .line 352
    iput-object v13, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$sendSMSInternal$1;->L$2:Ljava/lang/Object;

    .line 353
    .line 354
    iput-object v14, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$sendSMSInternal$1;->L$3:Ljava/lang/Object;

    .line 355
    .line 356
    iput-object v15, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$sendSMSInternal$1;->L$4:Ljava/lang/Object;

    .line 357
    .line 358
    iput-object v3, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$sendSMSInternal$1;->L$5:Ljava/lang/Object;

    .line 359
    .line 360
    iput-object v0, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$sendSMSInternal$1;->L$6:Ljava/lang/Object;

    .line 361
    .line 362
    iput v10, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$sendSMSInternal$1;->label:I

    .line 363
    .line 364
    invoke-virtual {v4, v5, v2, v6}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask;->perform(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 365
    .line 366
    .line 367
    move-result-object v2

    .line 368
    if-ne v2, v1, :cond_6

    .line 369
    .line 370
    goto :goto_5

    .line 371
    :cond_6
    move-object v4, v2

    .line 372
    move-object v2, v0

    .line 373
    move-object v0, v4

    .line 374
    move-object v10, v12

    .line 375
    goto/16 :goto_2

    .line 376
    .line 377
    :goto_4
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 378
    .line 379
    instance-of v5, v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 380
    .line 381
    if-eqz v5, :cond_10

    .line 382
    .line 383
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 384
    .line 385
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    .line 386
    .line 387
    .line 388
    move-result-object v0

    .line 389
    check-cast v0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Result;

    .line 390
    .line 391
    sget-object v5, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;->Companion:Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options$Companion;

    .line 392
    .line 393
    invoke-virtual {v10}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->getBundleInfo$AMSUIKit_release()Lcom/apple/mediaservices/amskit/AndroidBundleInfo;

    .line 394
    .line 395
    .line 396
    move-result-object v5

    .line 397
    new-instance v7, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;

    .line 398
    .line 399
    invoke-direct {v7, v2, v5}, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;-><init>(Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;)V

    .line 400
    .line 401
    .line 402
    invoke-virtual {v10}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->getAmsKit$AMSUIKit_release()Lcom/apple/mediaservices/amskit/AMSKit;

    .line 403
    .line 404
    .line 405
    move-result-object v2

    .line 406
    invoke-virtual {v3}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;->make()Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;

    .line 407
    .line 408
    .line 409
    move-result-object v3

    .line 410
    invoke-virtual {v7, v2, v3}, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;->withHandler(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$IHandler;)V

    .line 411
    .line 412
    .line 413
    invoke-virtual {v7}, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;->build()Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;

    .line 414
    .line 415
    .line 416
    move-result-object v2

    .line 417
    sget-object v3, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask;->INSTANCE:Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask;

    .line 418
    .line 419
    invoke-virtual {v10}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->getAmsKit$AMSUIKit_release()Lcom/apple/mediaservices/amskit/AMSKit;

    .line 420
    .line 421
    .line 422
    move-result-object v5

    .line 423
    iput-object v4, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$sendSMSInternal$1;->L$0:Ljava/lang/Object;

    .line 424
    .line 425
    iput-object v13, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$sendSMSInternal$1;->L$1:Ljava/lang/Object;

    .line 426
    .line 427
    iput-object v14, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$sendSMSInternal$1;->L$2:Ljava/lang/Object;

    .line 428
    .line 429
    iput-object v15, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$sendSMSInternal$1;->L$3:Ljava/lang/Object;

    .line 430
    .line 431
    iput-object v11, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$sendSMSInternal$1;->L$4:Ljava/lang/Object;

    .line 432
    .line 433
    iput-object v11, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$sendSMSInternal$1;->L$5:Ljava/lang/Object;

    .line 434
    .line 435
    iput-object v11, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$sendSMSInternal$1;->L$6:Ljava/lang/Object;

    .line 436
    .line 437
    iput v9, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$sendSMSInternal$1;->label:I

    .line 438
    .line 439
    invoke-virtual {v3, v5, v0, v2, v6}, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask;->perform(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Result;Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 440
    .line 441
    .line 442
    move-result-object v0

    .line 443
    if-ne v0, v1, :cond_7

    .line 444
    .line 445
    :goto_5
    return-object v1

    .line 446
    :cond_7
    move-object v3, v13

    .line 447
    move-object v2, v14

    .line 448
    move-object v1, v15

    .line 449
    :goto_6
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 450
    .line 451
    instance-of v5, v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 452
    .line 453
    if-eqz v5, :cond_e

    .line 454
    .line 455
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 456
    .line 457
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    .line 458
    .line 459
    .line 460
    move-result-object v0

    .line 461
    move-object v5, v0

    .line 462
    check-cast v5, Ljava/lang/AutoCloseable;

    .line 463
    .line 464
    :try_start_0
    move-object v0, v5

    .line 465
    check-cast v0, Lcom/apple/mediaservices/amskit/network/HTTPResponse;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 466
    .line 467
    :try_start_1
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->getBody()[B

    .line 468
    .line 469
    .line 470
    move-result-object v6

    .line 471
    invoke-static {v6}, LGj/w;->w([B)Ljava/lang/String;

    .line 472
    .line 473
    .line 474
    move-result-object v6

    .line 475
    sget-object v7, Lgk/c;->d:Lgk/c$a;

    .line 476
    .line 477
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 478
    .line 479
    .line 480
    sget-object v8, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SendSMSResponse;->Companion:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SendSMSResponse$Companion;

    .line 481
    .line 482
    invoke-virtual {v8}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SendSMSResponse$Companion;->serializer()Lbk/c;

    .line 483
    .line 484
    .line 485
    move-result-object v8

    .line 486
    invoke-virtual {v7, v8, v6}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 487
    .line 488
    .line 489
    move-result-object v6

    .line 490
    check-cast v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SendSMSResponse;
    :try_end_1
    .catch Lbk/i; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 491
    .line 492
    :try_start_2
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->isStatusCodeSuccessful()Z

    .line 493
    .line 494
    .line 495
    move-result v0

    .line 496
    if-eqz v0, :cond_8

    .line 497
    .line 498
    invoke-virtual {v6}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSResponse;->getSubCode()Ljava/lang/Integer;

    .line 499
    .line 500
    .line 501
    move-result-object v0

    .line 502
    if-eqz v0, :cond_a

    .line 503
    .line 504
    invoke-virtual {v6}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSResponse;->getSubCode()Ljava/lang/Integer;

    .line 505
    .line 506
    .line 507
    move-result-object v0

    .line 508
    sget-object v7, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SubCode;->Success:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SubCode;

    .line 509
    .line 510
    invoke-virtual {v7}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SubCode;->getCode()I

    .line 511
    .line 512
    .line 513
    move-result v7

    .line 514
    if-nez v0, :cond_9

    .line 515
    .line 516
    :cond_8
    move-object v15, v1

    .line 517
    goto :goto_8

    .line 518
    :cond_9
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 519
    .line 520
    .line 521
    move-result v0

    .line 522
    if-ne v0, v7, :cond_8

    .line 523
    .line 524
    goto :goto_7

    .line 525
    :catchall_0
    move-exception v0

    .line 526
    move-object v1, v0

    .line 527
    goto/16 :goto_b

    .line 528
    .line 529
    :cond_a
    :goto_7
    invoke-virtual {v6}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSResponse;->getErrorMessage()Ljava/lang/String;

    .line 530
    .line 531
    .line 532
    move-result-object v0

    .line 533
    if-nez v0, :cond_8

    .line 534
    .line 535
    invoke-virtual {v6}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSResponse;->getErrorMessageKey()Ljava/lang/String;

    .line 536
    .line 537
    .line 538
    move-result-object v0

    .line 539
    if-nez v0, :cond_8

    .line 540
    .line 541
    invoke-virtual {v6}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SendSMSResponse;->getSessionId()Ljava/lang/String;

    .line 542
    .line 543
    .line 544
    move-result-object v0

    .line 545
    if-eqz v0, :cond_b

    .line 546
    .line 547
    invoke-virtual {v6}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SendSMSResponse;->getSessionId()Ljava/lang/String;

    .line 548
    .line 549
    .line 550
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;

    .line 551
    .line 552
    invoke-virtual {v6}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SendSMSResponse;->getSessionId()Ljava/lang/String;

    .line 553
    .line 554
    .line 555
    move-result-object v6

    .line 556
    move-object/from16 p0, v0

    .line 557
    .line 558
    move-object/from16 p4, v1

    .line 559
    .line 560
    move-object/from16 p5, v2

    .line 561
    .line 562
    move-object/from16 p2, v3

    .line 563
    .line 564
    move-object/from16 p1, v4

    .line 565
    .line 566
    move-object/from16 p3, v6

    .line 567
    .line 568
    invoke-direct/range {p0 .. p5}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 569
    .line 570
    .line 571
    move-object/from16 v0, p0

    .line 572
    .line 573
    invoke-static {v5, v11}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 574
    .line 575
    .line 576
    return-object v0

    .line 577
    :cond_b
    :try_start_3
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;

    .line 578
    .line 579
    sget-object v1, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;->GeneralError:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;

    .line 580
    .line 581
    const-string v2, "got a successful response where sessionId is null"

    .line 582
    .line 583
    const/4 v3, 0x0

    .line 584
    const/4 v4, 0x0

    .line 585
    const/4 v6, 0x6

    .line 586
    const/4 v7, 0x0

    .line 587
    move-object/from16 p0, v0

    .line 588
    .line 589
    move-object/from16 p1, v1

    .line 590
    .line 591
    move-object/from16 p4, v2

    .line 592
    .line 593
    move-object/from16 p2, v3

    .line 594
    .line 595
    move-object/from16 p3, v4

    .line 596
    .line 597
    move/from16 p5, v6

    .line 598
    .line 599
    move-object/from16 p6, v7

    .line 600
    .line 601
    invoke-direct/range {p0 .. p6}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;ILkotlin/jvm/internal/g;)V

    .line 602
    .line 603
    .line 604
    throw v0

    .line 605
    :goto_8
    invoke-virtual {v6}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSResponse;->getErrorMessageKey()Ljava/lang/String;

    .line 606
    .line 607
    .line 608
    move-result-object v0

    .line 609
    if-nez v0, :cond_d

    .line 610
    .line 611
    invoke-virtual {v6}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSResponse;->getErrorMessage()Ljava/lang/String;

    .line 612
    .line 613
    .line 614
    move-result-object v0

    .line 615
    if-nez v0, :cond_d

    .line 616
    .line 617
    invoke-virtual {v6}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSResponse;->getSubCode()Ljava/lang/Integer;

    .line 618
    .line 619
    .line 620
    move-result-object v0

    .line 621
    if-eqz v0, :cond_c

    .line 622
    .line 623
    invoke-virtual {v6}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSResponse;->getSubCode()Ljava/lang/Integer;

    .line 624
    .line 625
    .line 626
    move-result-object v0

    .line 627
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 628
    .line 629
    .line 630
    move-result v0

    .line 631
    if-ltz v0, :cond_c

    .line 632
    .line 633
    invoke-virtual {v6}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSResponse;->getSubCode()Ljava/lang/Integer;

    .line 634
    .line 635
    .line 636
    move-result-object v0

    .line 637
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 638
    .line 639
    .line 640
    move-result v0

    .line 641
    invoke-static {v0, v15}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt;->handleSubCodeErrorFromApi(ILjava/lang/String;)Ljava/lang/Void;

    .line 642
    .line 643
    .line 644
    new-instance v0, Lai/h;

    .line 645
    .line 646
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 647
    .line 648
    .line 649
    throw v0

    .line 650
    :cond_c
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;

    .line 651
    .line 652
    sget-object v1, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;->GeneralError:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;

    .line 653
    .line 654
    const-string v2, "unknown error"

    .line 655
    .line 656
    const/4 v3, 0x0

    .line 657
    const/4 v4, 0x0

    .line 658
    const/4 v6, 0x6

    .line 659
    const/4 v7, 0x0

    .line 660
    move-object/from16 p0, v0

    .line 661
    .line 662
    move-object/from16 p1, v1

    .line 663
    .line 664
    move-object/from16 p4, v2

    .line 665
    .line 666
    move-object/from16 p2, v3

    .line 667
    .line 668
    move-object/from16 p3, v4

    .line 669
    .line 670
    move/from16 p5, v6

    .line 671
    .line 672
    move-object/from16 p6, v7

    .line 673
    .line 674
    invoke-direct/range {p0 .. p6}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;ILkotlin/jvm/internal/g;)V

    .line 675
    .line 676
    .line 677
    throw v0

    .line 678
    :cond_d
    invoke-virtual {v6}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSResponse;->getErrorMessageKey()Ljava/lang/String;

    .line 679
    .line 680
    .line 681
    move-result-object v0

    .line 682
    invoke-static {v0}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt;->handleErrorMessageFromApi(Ljava/lang/String;)Ljava/lang/Void;

    .line 683
    .line 684
    .line 685
    new-instance v0, Lai/h;

    .line 686
    .line 687
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 688
    .line 689
    .line 690
    throw v0

    .line 691
    :catch_0
    move-exception v0

    .line 692
    move-object v15, v1

    .line 693
    goto :goto_9

    .line 694
    :catch_1
    move-exception v0

    .line 695
    move-object v15, v1

    .line 696
    goto :goto_a

    .line 697
    :goto_9
    new-instance v1, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;

    .line 698
    .line 699
    sget-object v2, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;->GeneralError:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;

    .line 700
    .line 701
    const/4 v3, 0x0

    .line 702
    const/4 v4, 0x0

    .line 703
    const/16 v6, 0x8

    .line 704
    .line 705
    move-object/from16 p3, v0

    .line 706
    .line 707
    move-object/from16 p0, v1

    .line 708
    .line 709
    move-object/from16 p1, v2

    .line 710
    .line 711
    move-object/from16 p6, v3

    .line 712
    .line 713
    move-object/from16 p4, v4

    .line 714
    .line 715
    move/from16 p5, v6

    .line 716
    .line 717
    move-object/from16 p2, v15

    .line 718
    .line 719
    invoke-direct/range {p0 .. p6}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;ILkotlin/jvm/internal/g;)V

    .line 720
    .line 721
    .line 722
    move-object/from16 v0, p0

    .line 723
    .line 724
    throw v0

    .line 725
    :goto_a
    new-instance v1, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;

    .line 726
    .line 727
    sget-object v2, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;->GeneralError:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;

    .line 728
    .line 729
    const/4 v3, 0x0

    .line 730
    const/4 v4, 0x0

    .line 731
    const/16 v6, 0x8

    .line 732
    .line 733
    move-object/from16 p3, v0

    .line 734
    .line 735
    move-object/from16 p0, v1

    .line 736
    .line 737
    move-object/from16 p1, v2

    .line 738
    .line 739
    move-object/from16 p6, v3

    .line 740
    .line 741
    move-object/from16 p4, v4

    .line 742
    .line 743
    move/from16 p5, v6

    .line 744
    .line 745
    move-object/from16 p2, v15

    .line 746
    .line 747
    invoke-direct/range {p0 .. p6}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;ILkotlin/jvm/internal/g;)V

    .line 748
    .line 749
    .line 750
    move-object/from16 v0, p0

    .line 751
    .line 752
    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 753
    :goto_b
    :try_start_4
    throw v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 754
    :catchall_1
    move-exception v0

    .line 755
    invoke-static {v5, v1}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 756
    .line 757
    .line 758
    throw v0

    .line 759
    :cond_e
    move-object v15, v1

    .line 760
    instance-of v1, v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 761
    .line 762
    if-eqz v1, :cond_f

    .line 763
    .line 764
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 765
    .line 766
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 767
    .line 768
    .line 769
    move-result-object v0

    .line 770
    new-instance v1, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;

    .line 771
    .line 772
    sget-object v2, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;->GeneralError:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;

    .line 773
    .line 774
    const-string v3, "error executing send-sms-code request"

    .line 775
    .line 776
    invoke-direct {v1, v2, v15, v0, v3}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 777
    .line 778
    .line 779
    throw v1

    .line 780
    :cond_f
    new-instance v0, Lai/n;

    .line 781
    .line 782
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 783
    .line 784
    .line 785
    throw v0

    .line 786
    :cond_10
    instance-of v1, v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 787
    .line 788
    if-eqz v1, :cond_11

    .line 789
    .line 790
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 791
    .line 792
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 793
    .line 794
    .line 795
    move-result-object v0

    .line 796
    new-instance v1, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;

    .line 797
    .line 798
    sget-object v2, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;->GeneralError:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;

    .line 799
    .line 800
    const-string v3, "error encoding send-sms-code request"

    .line 801
    .line 802
    invoke-direct {v1, v2, v15, v0, v3}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 803
    .line 804
    .line 805
    throw v1

    .line 806
    :cond_11
    new-instance v0, Lai/n;

    .line 807
    .line 808
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 809
    .line 810
    .line 811
    throw v0

    .line 812
    :cond_12
    instance-of v0, v4, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 813
    .line 814
    if-eqz v0, :cond_13

    .line 815
    .line 816
    check-cast v4, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 817
    .line 818
    invoke-virtual {v4}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 819
    .line 820
    .line 821
    move-result-object v0

    .line 822
    new-instance v1, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;

    .line 823
    .line 824
    sget-object v2, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;->GeneralError:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;

    .line 825
    .line 826
    const-string v3, "failed to get send-sms-code url"

    .line 827
    .line 828
    invoke-direct {v1, v2, v15, v0, v3}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 829
    .line 830
    .line 831
    throw v1

    .line 832
    :cond_13
    new-instance v0, Lai/n;

    .line 833
    .line 834
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 835
    .line 836
    .line 837
    throw v0

    .line 838
    :cond_14
    instance-of v1, v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 839
    .line 840
    if-eqz v1, :cond_15

    .line 841
    .line 842
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 843
    .line 844
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 845
    .line 846
    .line 847
    move-result-object v0

    .line 848
    new-instance v1, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;

    .line 849
    .line 850
    sget-object v2, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;->GeneralError:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;

    .line 851
    .line 852
    const-string v3, "failed to load bag"

    .line 853
    .line 854
    invoke-direct {v1, v2, v15, v0, v3}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 855
    .line 856
    .line 857
    throw v1

    .line 858
    :cond_15
    new-instance v0, Lai/n;

    .line 859
    .line 860
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 861
    .line 862
    .line 863
    throw v0
.end method

.method public static synthetic sendSMSInternal$default(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Ljava/lang/String;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;
        }
    .end annotation

    .line 1
    and-int/lit8 v0, p8, 0x20

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 p6, 0x0

    .line 6
    :cond_0
    move-object v0, p0

    .line 7
    move-object v1, p1

    .line 8
    move-object v2, p2

    .line 9
    move-object v3, p3

    .line 10
    move-object v4, p4

    .line 11
    move-object v5, p5

    .line 12
    move-object v6, p6

    .line 13
    move-object v7, p7

    .line 14
    invoke-static/range {v0 .. v7}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt;->sendSMSInternal(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public static final verifySMS(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Ljava/lang/String;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;",
            "Ljava/lang/String;",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->getScope$AMSUIKit_release()LNj/G;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, LNj/G;->getCoroutineContext()Lei/e;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$verifySMS$2;

    .line 10
    .line 11
    const/4 v6, 0x0

    .line 12
    move-object v2, p0

    .line 13
    move-object v3, p1

    .line 14
    move-object v4, p2

    .line 15
    move-object v5, p3

    .line 16
    invoke-direct/range {v1 .. v6}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$verifySMS$2;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Ljava/lang/String;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Lkotlin/coroutines/Continuation;)V

    .line 17
    .line 18
    .line 19
    invoke-static {v0, v1, p4}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 24
    .line 25
    if-ne p0, p1, :cond_0

    .line 26
    .line 27
    return-object p0

    .line 28
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 29
    .line 30
    return-object p0
.end method

.method public static final verifySMSInternal(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Ljava/lang/String;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;",
            "Ljava/lang/String;",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p4

    .line 2
    .line 3
    instance-of v1, v0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$verifySMSInternal$1;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    move-object v1, v0

    .line 8
    check-cast v1, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$verifySMSInternal$1;

    .line 9
    .line 10
    iget v2, v1, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$verifySMSInternal$1;->label:I

    .line 11
    .line 12
    const/high16 v3, -0x80000000

    .line 13
    .line 14
    and-int v4, v2, v3

    .line 15
    .line 16
    if-eqz v4, :cond_0

    .line 17
    .line 18
    sub-int/2addr v2, v3

    .line 19
    iput v2, v1, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$verifySMSInternal$1;->label:I

    .line 20
    .line 21
    :goto_0
    move-object v6, v1

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    new-instance v1, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$verifySMSInternal$1;

    .line 24
    .line 25
    invoke-direct {v1, v0}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$verifySMSInternal$1;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :goto_1
    iget-object v0, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$verifySMSInternal$1;->result:Ljava/lang/Object;

    .line 30
    .line 31
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 32
    .line 33
    iget v2, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$verifySMSInternal$1;->label:I

    .line 34
    .line 35
    const/4 v9, 0x3

    .line 36
    const/4 v10, 0x2

    .line 37
    const/4 v11, 0x1

    .line 38
    const/4 v12, 0x0

    .line 39
    if-eqz v2, :cond_4

    .line 40
    .line 41
    if-eq v2, v11, :cond_3

    .line 42
    .line 43
    if-eq v2, v10, :cond_2

    .line 44
    .line 45
    if-ne v2, v9, :cond_1

    .line 46
    .line 47
    iget-object v1, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$verifySMSInternal$1;->L$0:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast v1, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;

    .line 50
    .line 51
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    goto/16 :goto_5

    .line 55
    .line 56
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 57
    .line 58
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 59
    .line 60
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    throw v0

    .line 64
    :cond_2
    iget-object v2, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$verifySMSInternal$1;->L$3:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast v2, Lcom/apple/mediaservices/amskit/bag/Bag;

    .line 67
    .line 68
    iget-object v3, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$verifySMSInternal$1;->L$2:Ljava/lang/Object;

    .line 69
    .line 70
    check-cast v3, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;

    .line 71
    .line 72
    iget-object v4, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$verifySMSInternal$1;->L$1:Ljava/lang/Object;

    .line 73
    .line 74
    check-cast v4, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;

    .line 75
    .line 76
    iget-object v5, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$verifySMSInternal$1;->L$0:Ljava/lang/Object;

    .line 77
    .line 78
    check-cast v5, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    .line 79
    .line 80
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    move-object v14, v4

    .line 84
    goto/16 :goto_3

    .line 85
    .line 86
    :cond_3
    iget-object v2, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$verifySMSInternal$1;->L$3:Ljava/lang/Object;

    .line 87
    .line 88
    check-cast v2, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;

    .line 89
    .line 90
    iget-object v3, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$verifySMSInternal$1;->L$2:Ljava/lang/Object;

    .line 91
    .line 92
    check-cast v3, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;

    .line 93
    .line 94
    iget-object v4, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$verifySMSInternal$1;->L$1:Ljava/lang/Object;

    .line 95
    .line 96
    check-cast v4, Ljava/lang/String;

    .line 97
    .line 98
    iget-object v5, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$verifySMSInternal$1;->L$0:Ljava/lang/Object;

    .line 99
    .line 100
    check-cast v5, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    .line 101
    .line 102
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    move-object v15, v2

    .line 106
    move-object v14, v3

    .line 107
    move-object v13, v4

    .line 108
    move-object v2, v0

    .line 109
    move-object v0, v5

    .line 110
    goto :goto_2

    .line 111
    :cond_4
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual/range {p0 .. p0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->getBagService$AMSUIKit_release()Lcom/apple/mediaservices/amskit/bag/BagService;

    .line 115
    .line 116
    .line 117
    move-result-object v2

    .line 118
    move-object/from16 v0, p0

    .line 119
    .line 120
    iput-object v0, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$verifySMSInternal$1;->L$0:Ljava/lang/Object;

    .line 121
    .line 122
    move-object/from16 v13, p1

    .line 123
    .line 124
    iput-object v13, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$verifySMSInternal$1;->L$1:Ljava/lang/Object;

    .line 125
    .line 126
    move-object/from16 v14, p2

    .line 127
    .line 128
    iput-object v14, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$verifySMSInternal$1;->L$2:Ljava/lang/Object;

    .line 129
    .line 130
    move-object/from16 v15, p3

    .line 131
    .line 132
    iput-object v15, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$verifySMSInternal$1;->L$3:Ljava/lang/Object;

    .line 133
    .line 134
    iput v11, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$verifySMSInternal$1;->label:I

    .line 135
    .line 136
    const/4 v7, 0x7

    .line 137
    const/4 v8, 0x0

    .line 138
    const/4 v3, 0x0

    .line 139
    const/4 v4, 0x0

    .line 140
    const/4 v5, 0x0

    .line 141
    invoke-static/range {v2 .. v8}, Lcom/apple/mediaservices/amskit/bag/BagService;->createBag$default(Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/bag/BagService$ExpiredDataUsage;Lcom/apple/mediaservices/amskit/bag/BagService$AutoUpdatePolicy;ZLkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v2

    .line 145
    if-ne v2, v1, :cond_5

    .line 146
    .line 147
    goto/16 :goto_4

    .line 148
    .line 149
    :cond_5
    :goto_2
    check-cast v2, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 150
    .line 151
    instance-of v3, v2, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 152
    .line 153
    if-eqz v3, :cond_12

    .line 154
    .line 155
    check-cast v2, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 156
    .line 157
    invoke-virtual {v2}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v2

    .line 161
    check-cast v2, Lcom/apple/mediaservices/amskit/bag/Bag;

    .line 162
    .line 163
    const-string v3, "verifySMSCode"

    .line 164
    .line 165
    invoke-interface {v2, v3}, Lcom/apple/mediaservices/amskit/bag/Bag;->urlForKey(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 166
    .line 167
    .line 168
    move-result-object v3

    .line 169
    instance-of v4, v3, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 170
    .line 171
    if-eqz v4, :cond_10

    .line 172
    .line 173
    check-cast v3, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 174
    .line 175
    invoke-virtual {v3}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object v3

    .line 179
    check-cast v3, Ljava/net/URL;

    .line 180
    .line 181
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->getAmsKit$AMSUIKit_release()Lcom/apple/mediaservices/amskit/AMSKit;

    .line 182
    .line 183
    .line 184
    move-result-object v4

    .line 185
    invoke-virtual {v4}, Lcom/apple/mediaservices/amskit/AMSKit;->getDeviceInfo()Lcom/apple/mediaservices/amskit/device/IDeviceInfo;

    .line 186
    .line 187
    .line 188
    move-result-object v4

    .line 189
    invoke-virtual {v4}, Lcom/apple/mediaservices/amskit/device/IDeviceInfo;->getDeviceId()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v4

    .line 193
    invoke-virtual {v3}, Ljava/net/URL;->toExternalForm()Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object v3

    .line 197
    const-string v5, "toExternalForm(...)"

    .line 198
    .line 199
    invoke-static {v3, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 200
    .line 201
    .line 202
    invoke-static {v3}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 203
    .line 204
    .line 205
    move-result-object v3

    .line 206
    invoke-virtual {v3}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 207
    .line 208
    .line 209
    move-result-object v3

    .line 210
    const-string v5, "guid"

    .line 211
    .line 212
    invoke-virtual {v3, v5, v4}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 213
    .line 214
    .line 215
    move-result-object v3

    .line 216
    invoke-virtual {v3}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 217
    .line 218
    .line 219
    move-result-object v3

    .line 220
    sget-object v4, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options;->Companion:Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options$Companion;

    .line 221
    .line 222
    new-instance v4, Ljava/net/URL;

    .line 223
    .line 224
    invoke-virtual {v3}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object v3

    .line 228
    invoke-direct {v4, v3}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 229
    .line 230
    .line 231
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->getBundleInfo$AMSUIKit_release()Lcom/apple/mediaservices/amskit/AndroidBundleInfo;

    .line 232
    .line 233
    .line 234
    move-result-object v3

    .line 235
    new-instance v5, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;

    .line 236
    .line 237
    invoke-direct {v5, v4, v2, v3}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;-><init>(Ljava/net/URL;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;)V

    .line 238
    .line 239
    .line 240
    sget-object v3, Lgk/c;->d:Lgk/c$a;

    .line 241
    .line 242
    new-instance v4, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/VerySMSRequest;

    .line 243
    .line 244
    invoke-virtual {v14}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;->getMsisdn()Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    move-result-object v7

    .line 248
    invoke-virtual {v14}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;->getProductCode()Ljava/lang/String;

    .line 249
    .line 250
    .line 251
    move-result-object v8

    .line 252
    invoke-virtual {v14}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;->getSessionId()Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object v11

    .line 256
    invoke-direct {v4, v7, v8, v13, v11}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/VerySMSRequest;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 257
    .line 258
    .line 259
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 260
    .line 261
    .line 262
    sget-object v7, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/VerySMSRequest;->Companion:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/VerySMSRequest$Companion;

    .line 263
    .line 264
    invoke-virtual {v7}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/VerySMSRequest$Companion;->serializer()Lbk/c;

    .line 265
    .line 266
    .line 267
    move-result-object v7

    .line 268
    invoke-virtual {v3, v7, v4}, Lgk/c;->d(Lbk/c;Ljava/lang/Object;)Ljava/lang/String;

    .line 269
    .line 270
    .line 271
    move-result-object v3

    .line 272
    new-instance v4, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Raw;

    .line 273
    .line 274
    const-string v7, "application/json"

    .line 275
    .line 276
    invoke-direct {v4, v7}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Raw;-><init>(Ljava/lang/String;)V

    .line 277
    .line 278
    .line 279
    invoke-virtual {v5, v3, v4}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;->withBody(Ljava/lang/String;Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$StringEncoding;)V

    .line 280
    .line 281
    .line 282
    sget-object v3, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;->Post:Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;

    .line 283
    .line 284
    invoke-virtual {v5, v3}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;->setMethod(Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;)V

    .line 285
    .line 286
    .line 287
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->getAccount$AMSUIKit_release()Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 288
    .line 289
    .line 290
    move-result-object v3

    .line 291
    invoke-virtual {v5, v3}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;->setAccount(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;)V

    .line 292
    .line 293
    .line 294
    invoke-virtual {v5}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;->build()Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options;

    .line 295
    .line 296
    .line 297
    move-result-object v3

    .line 298
    sget-object v4, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask;->INSTANCE:Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask;

    .line 299
    .line 300
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->getAmsKit$AMSUIKit_release()Lcom/apple/mediaservices/amskit/AMSKit;

    .line 301
    .line 302
    .line 303
    move-result-object v5

    .line 304
    iput-object v0, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$verifySMSInternal$1;->L$0:Ljava/lang/Object;

    .line 305
    .line 306
    iput-object v14, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$verifySMSInternal$1;->L$1:Ljava/lang/Object;

    .line 307
    .line 308
    iput-object v15, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$verifySMSInternal$1;->L$2:Ljava/lang/Object;

    .line 309
    .line 310
    iput-object v2, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$verifySMSInternal$1;->L$3:Ljava/lang/Object;

    .line 311
    .line 312
    iput v10, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$verifySMSInternal$1;->label:I

    .line 313
    .line 314
    invoke-virtual {v4, v5, v3, v6}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask;->perform(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 315
    .line 316
    .line 317
    move-result-object v3

    .line 318
    if-ne v3, v1, :cond_6

    .line 319
    .line 320
    goto :goto_4

    .line 321
    :cond_6
    move-object v5, v0

    .line 322
    move-object v0, v3

    .line 323
    move-object v3, v15

    .line 324
    :goto_3
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 325
    .line 326
    instance-of v4, v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 327
    .line 328
    if-eqz v4, :cond_e

    .line 329
    .line 330
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 331
    .line 332
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    .line 333
    .line 334
    .line 335
    move-result-object v0

    .line 336
    check-cast v0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Result;

    .line 337
    .line 338
    sget-object v4, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;->Companion:Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options$Companion;

    .line 339
    .line 340
    invoke-virtual {v5}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->getBundleInfo$AMSUIKit_release()Lcom/apple/mediaservices/amskit/AndroidBundleInfo;

    .line 341
    .line 342
    .line 343
    move-result-object v4

    .line 344
    new-instance v7, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;

    .line 345
    .line 346
    invoke-direct {v7, v2, v4}, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;-><init>(Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;)V

    .line 347
    .line 348
    .line 349
    invoke-virtual {v5}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->getAmsKit$AMSUIKit_release()Lcom/apple/mediaservices/amskit/AMSKit;

    .line 350
    .line 351
    .line 352
    move-result-object v2

    .line 353
    invoke-virtual {v3}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;->make()Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;

    .line 354
    .line 355
    .line 356
    move-result-object v3

    .line 357
    invoke-virtual {v7, v2, v3}, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;->withHandler(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$IHandler;)V

    .line 358
    .line 359
    .line 360
    invoke-virtual {v7}, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;->build()Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;

    .line 361
    .line 362
    .line 363
    move-result-object v2

    .line 364
    sget-object v3, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask;->INSTANCE:Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask;

    .line 365
    .line 366
    invoke-virtual {v5}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;->getAmsKit$AMSUIKit_release()Lcom/apple/mediaservices/amskit/AMSKit;

    .line 367
    .line 368
    .line 369
    move-result-object v4

    .line 370
    iput-object v14, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$verifySMSInternal$1;->L$0:Ljava/lang/Object;

    .line 371
    .line 372
    iput-object v12, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$verifySMSInternal$1;->L$1:Ljava/lang/Object;

    .line 373
    .line 374
    iput-object v12, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$verifySMSInternal$1;->L$2:Ljava/lang/Object;

    .line 375
    .line 376
    iput-object v12, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$verifySMSInternal$1;->L$3:Ljava/lang/Object;

    .line 377
    .line 378
    iput v9, v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt$verifySMSInternal$1;->label:I

    .line 379
    .line 380
    invoke-virtual {v3, v4, v0, v2, v6}, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask;->perform(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Result;Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 381
    .line 382
    .line 383
    move-result-object v0

    .line 384
    if-ne v0, v1, :cond_7

    .line 385
    .line 386
    :goto_4
    return-object v1

    .line 387
    :cond_7
    move-object v1, v14

    .line 388
    :goto_5
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 389
    .line 390
    instance-of v2, v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 391
    .line 392
    if-eqz v2, :cond_c

    .line 393
    .line 394
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 395
    .line 396
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    .line 397
    .line 398
    .line 399
    move-result-object v0

    .line 400
    move-object v2, v0

    .line 401
    check-cast v2, Ljava/lang/AutoCloseable;

    .line 402
    .line 403
    :try_start_0
    move-object v0, v2

    .line 404
    check-cast v0, Lcom/apple/mediaservices/amskit/network/HTTPResponse;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 405
    .line 406
    :try_start_1
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->getBody()[B

    .line 407
    .line 408
    .line 409
    move-result-object v0

    .line 410
    invoke-static {v0}, LGj/w;->w([B)Ljava/lang/String;

    .line 411
    .line 412
    .line 413
    move-result-object v0

    .line 414
    sget-object v3, Lgk/c;->d:Lgk/c$a;

    .line 415
    .line 416
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 417
    .line 418
    .line 419
    sget-object v4, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/VerySMSResponse;->Companion:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/VerySMSResponse$Companion;

    .line 420
    .line 421
    invoke-virtual {v4}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/VerySMSResponse$Companion;->serializer()Lbk/c;

    .line 422
    .line 423
    .line 424
    move-result-object v4

    .line 425
    invoke-virtual {v3, v4, v0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 426
    .line 427
    .line 428
    move-result-object v0

    .line 429
    check-cast v0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/VerySMSResponse;
    :try_end_1
    .catch Lbk/i; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 430
    .line 431
    :try_start_2
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSResponse;->getSubCode()Ljava/lang/Integer;

    .line 432
    .line 433
    .line 434
    move-result-object v3

    .line 435
    if-nez v3, :cond_8

    .line 436
    .line 437
    goto :goto_6

    .line 438
    :cond_8
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 439
    .line 440
    .line 441
    move-result v3

    .line 442
    const/4 v4, 0x1

    .line 443
    if-ne v3, v4, :cond_9

    .line 444
    .line 445
    invoke-virtual {v1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;->getSessionId()Ljava/lang/String;

    .line 446
    .line 447
    .line 448
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 449
    .line 450
    invoke-static {v2, v12}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 451
    .line 452
    .line 453
    return-object v0

    .line 454
    :catchall_0
    move-exception v0

    .line 455
    move-object v1, v0

    .line 456
    goto/16 :goto_9

    .line 457
    .line 458
    :cond_9
    :goto_6
    :try_start_3
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSResponse;->getErrorMessageKey()Ljava/lang/String;

    .line 459
    .line 460
    .line 461
    move-result-object v3

    .line 462
    if-nez v3, :cond_b

    .line 463
    .line 464
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSResponse;->getErrorMessage()Ljava/lang/String;

    .line 465
    .line 466
    .line 467
    move-result-object v3

    .line 468
    if-nez v3, :cond_b

    .line 469
    .line 470
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSResponse;->getSubCode()Ljava/lang/Integer;

    .line 471
    .line 472
    .line 473
    move-result-object v3

    .line 474
    if-eqz v3, :cond_a

    .line 475
    .line 476
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSResponse;->getSubCode()Ljava/lang/Integer;

    .line 477
    .line 478
    .line 479
    move-result-object v3

    .line 480
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 481
    .line 482
    .line 483
    move-result v3

    .line 484
    if-ltz v3, :cond_a

    .line 485
    .line 486
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSResponse;->getSubCode()Ljava/lang/Integer;

    .line 487
    .line 488
    .line 489
    move-result-object v0

    .line 490
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 491
    .line 492
    .line 493
    move-result v0

    .line 494
    invoke-virtual {v1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;->getCarrierName()Ljava/lang/String;

    .line 495
    .line 496
    .line 497
    move-result-object v1

    .line 498
    invoke-static {v0, v1}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt;->handleSubCodeErrorFromApi(ILjava/lang/String;)Ljava/lang/Void;

    .line 499
    .line 500
    .line 501
    new-instance v0, Lai/h;

    .line 502
    .line 503
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 504
    .line 505
    .line 506
    throw v0

    .line 507
    :cond_a
    new-instance v3, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;

    .line 508
    .line 509
    sget-object v4, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;->GeneralError:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;

    .line 510
    .line 511
    const-string v7, "unknown error"

    .line 512
    .line 513
    const/4 v5, 0x0

    .line 514
    const/4 v6, 0x0

    .line 515
    const/4 v8, 0x6

    .line 516
    const/4 v9, 0x0

    .line 517
    invoke-direct/range {v3 .. v9}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;ILkotlin/jvm/internal/g;)V

    .line 518
    .line 519
    .line 520
    throw v3

    .line 521
    :cond_b
    invoke-virtual {v0}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSResponse;->getErrorMessageKey()Ljava/lang/String;

    .line 522
    .line 523
    .line 524
    move-result-object v0

    .line 525
    invoke-static {v0}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/SMSVerificationKt;->handleErrorMessageFromApi(Ljava/lang/String;)Ljava/lang/Void;

    .line 526
    .line 527
    .line 528
    new-instance v0, Lai/h;

    .line 529
    .line 530
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 531
    .line 532
    .line 533
    throw v0

    .line 534
    :catch_0
    move-exception v0

    .line 535
    move-object v6, v0

    .line 536
    goto :goto_7

    .line 537
    :catch_1
    move-exception v0

    .line 538
    move-object v6, v0

    .line 539
    goto :goto_8

    .line 540
    :goto_7
    new-instance v3, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;

    .line 541
    .line 542
    sget-object v4, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;->GeneralError:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;

    .line 543
    .line 544
    invoke-virtual {v1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;->getCarrierName()Ljava/lang/String;

    .line 545
    .line 546
    .line 547
    move-result-object v5

    .line 548
    const/4 v9, 0x0

    .line 549
    const/4 v7, 0x0

    .line 550
    const/16 v8, 0x8

    .line 551
    .line 552
    invoke-direct/range {v3 .. v9}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;ILkotlin/jvm/internal/g;)V

    .line 553
    .line 554
    .line 555
    throw v3

    .line 556
    :goto_8
    new-instance v3, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;

    .line 557
    .line 558
    sget-object v4, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;->GeneralError:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;

    .line 559
    .line 560
    invoke-virtual {v1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;->getCarrierName()Ljava/lang/String;

    .line 561
    .line 562
    .line 563
    move-result-object v5

    .line 564
    const/4 v9, 0x0

    .line 565
    const/4 v7, 0x0

    .line 566
    const/16 v8, 0x8

    .line 567
    .line 568
    invoke-direct/range {v3 .. v9}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;ILkotlin/jvm/internal/g;)V

    .line 569
    .line 570
    .line 571
    throw v3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 572
    :goto_9
    :try_start_4
    throw v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 573
    :catchall_1
    move-exception v0

    .line 574
    invoke-static {v2, v1}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 575
    .line 576
    .line 577
    throw v0

    .line 578
    :cond_c
    instance-of v2, v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 579
    .line 580
    if-eqz v2, :cond_d

    .line 581
    .line 582
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 583
    .line 584
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 585
    .line 586
    .line 587
    move-result-object v0

    .line 588
    new-instance v2, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;

    .line 589
    .line 590
    sget-object v3, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;->GeneralError:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;

    .line 591
    .line 592
    invoke-virtual {v1}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;->getCarrierName()Ljava/lang/String;

    .line 593
    .line 594
    .line 595
    move-result-object v1

    .line 596
    const-string v4, "verify sms execute task failed"

    .line 597
    .line 598
    invoke-direct {v2, v3, v1, v0, v4}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 599
    .line 600
    .line 601
    throw v2

    .line 602
    :cond_d
    new-instance v0, Lai/n;

    .line 603
    .line 604
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 605
    .line 606
    .line 607
    throw v0

    .line 608
    :cond_e
    instance-of v1, v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 609
    .line 610
    if-eqz v1, :cond_f

    .line 611
    .line 612
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 613
    .line 614
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 615
    .line 616
    .line 617
    move-result-object v0

    .line 618
    new-instance v1, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;

    .line 619
    .line 620
    sget-object v2, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;->GeneralError:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;

    .line 621
    .line 622
    invoke-virtual {v14}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;->getCarrierName()Ljava/lang/String;

    .line 623
    .line 624
    .line 625
    move-result-object v3

    .line 626
    const-string v4, "verify sms encode task failed"

    .line 627
    .line 628
    invoke-direct {v1, v2, v3, v0, v4}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 629
    .line 630
    .line 631
    throw v1

    .line 632
    :cond_f
    new-instance v0, Lai/n;

    .line 633
    .line 634
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 635
    .line 636
    .line 637
    throw v0

    .line 638
    :cond_10
    instance-of v0, v3, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 639
    .line 640
    if-eqz v0, :cond_11

    .line 641
    .line 642
    check-cast v3, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 643
    .line 644
    invoke-virtual {v3}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 645
    .line 646
    .line 647
    move-result-object v0

    .line 648
    new-instance v1, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;

    .line 649
    .line 650
    sget-object v2, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;->GeneralError:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;

    .line 651
    .line 652
    invoke-virtual {v14}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;->getCarrierName()Ljava/lang/String;

    .line 653
    .line 654
    .line 655
    move-result-object v3

    .line 656
    const-string v4, "failed to get send-sms-code url"

    .line 657
    .line 658
    invoke-direct {v1, v2, v3, v0, v4}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 659
    .line 660
    .line 661
    throw v1

    .line 662
    :cond_11
    new-instance v0, Lai/n;

    .line 663
    .line 664
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 665
    .line 666
    .line 667
    throw v0

    .line 668
    :cond_12
    instance-of v0, v2, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 669
    .line 670
    if-eqz v0, :cond_13

    .line 671
    .line 672
    check-cast v2, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 673
    .line 674
    invoke-virtual {v2}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 675
    .line 676
    .line 677
    move-result-object v0

    .line 678
    new-instance v1, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;

    .line 679
    .line 680
    sget-object v2, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;->GeneralError:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;

    .line 681
    .line 682
    invoke-virtual {v14}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;->getCarrierName()Ljava/lang/String;

    .line 683
    .line 684
    .line 685
    move-result-object v3

    .line 686
    const-string v4, "failed to load bag"

    .line 687
    .line 688
    invoke-direct {v1, v2, v3, v0, v4}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 689
    .line 690
    .line 691
    throw v1

    .line 692
    :cond_13
    new-instance v0, Lai/n;

    .line 693
    .line 694
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 695
    .line 696
    .line 697
    throw v0
.end method
