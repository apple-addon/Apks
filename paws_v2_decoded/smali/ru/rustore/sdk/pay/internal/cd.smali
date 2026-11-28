.class public final Lru/rustore/sdk/pay/internal/cd;
.super Ljava/lang/Object;
.source "_"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static a(Lorg/json/JSONObject;)Lru/rustore/sdk/pay/internal/ad;
    .locals 1

    .line 1
    :try_start_0
    const-string v0, "action_params"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "eventName"

    .line 8
    .line 9
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    if-eqz p0, :cond_7

    .line 14
    .line 15
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    sparse-switch v0, :sswitch_data_0

    .line 20
    .line 21
    .line 22
    goto/16 :goto_0

    .line 23
    .line 24
    :sswitch_0
    const-string v0, "form_client-validation-error-date"

    .line 25
    .line 26
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    if-nez p0, :cond_0

    .line 31
    .line 32
    goto/16 :goto_0

    .line 33
    .line 34
    :cond_0
    new-instance p0, Lru/rustore/sdk/pay/internal/ad$j;

    .line 35
    .line 36
    sget-object v0, Lru/rustore/sdk/pay/internal/wt;->c:Lru/rustore/sdk/pay/internal/wt;

    .line 37
    .line 38
    invoke-direct {p0, v0}, Lru/rustore/sdk/pay/internal/ad$j;-><init>(Lru/rustore/sdk/pay/internal/wt;)V

    .line 39
    .line 40
    .line 41
    goto/16 :goto_1

    .line 42
    .line 43
    :sswitch_1
    const-string v0, "form_client-validation-error-number"

    .line 44
    .line 45
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result p0

    .line 49
    if-nez p0, :cond_1

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_1
    new-instance p0, Lru/rustore/sdk/pay/internal/ad$j;

    .line 53
    .line 54
    sget-object v0, Lru/rustore/sdk/pay/internal/wt;->b:Lru/rustore/sdk/pay/internal/wt;

    .line 55
    .line 56
    invoke-direct {p0, v0}, Lru/rustore/sdk/pay/internal/ad$j;-><init>(Lru/rustore/sdk/pay/internal/wt;)V

    .line 57
    .line 58
    .line 59
    goto :goto_1

    .line 60
    :sswitch_2
    const-string v0, "form_server-validation-error"

    .line 61
    .line 62
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result p0

    .line 66
    if-nez p0, :cond_2

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_2
    new-instance p0, Lru/rustore/sdk/pay/internal/ad$j;

    .line 70
    .line 71
    sget-object v0, Lru/rustore/sdk/pay/internal/wt;->f:Lru/rustore/sdk/pay/internal/wt;

    .line 72
    .line 73
    invoke-direct {p0, v0}, Lru/rustore/sdk/pay/internal/ad$j;-><init>(Lru/rustore/sdk/pay/internal/wt;)V

    .line 74
    .line 75
    .line 76
    goto :goto_1

    .line 77
    :sswitch_3
    const-string v0, "form_client-validation-error"

    .line 78
    .line 79
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result p0

    .line 83
    if-nez p0, :cond_3

    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_3
    new-instance p0, Lru/rustore/sdk/pay/internal/ad$j;

    .line 87
    .line 88
    sget-object v0, Lru/rustore/sdk/pay/internal/wt;->a:Lru/rustore/sdk/pay/internal/wt;

    .line 89
    .line 90
    invoke-direct {p0, v0}, Lru/rustore/sdk/pay/internal/ad$j;-><init>(Lru/rustore/sdk/pay/internal/wt;)V

    .line 91
    .line 92
    .line 93
    goto :goto_1

    .line 94
    :sswitch_4
    const-string v0, "form_submit-button-click-all"

    .line 95
    .line 96
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result p0

    .line 100
    if-nez p0, :cond_4

    .line 101
    .line 102
    goto :goto_0

    .line 103
    :cond_4
    sget-object p0, Lru/rustore/sdk/pay/internal/ad$c;->a:Lru/rustore/sdk/pay/internal/ad$c;

    .line 104
    .line 105
    goto :goto_1

    .line 106
    :sswitch_5
    const-string v0, "form_client-validation-error-cvv"

    .line 107
    .line 108
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result p0

    .line 112
    if-nez p0, :cond_5

    .line 113
    .line 114
    goto :goto_0

    .line 115
    :cond_5
    new-instance p0, Lru/rustore/sdk/pay/internal/ad$j;

    .line 116
    .line 117
    sget-object v0, Lru/rustore/sdk/pay/internal/wt;->d:Lru/rustore/sdk/pay/internal/wt;

    .line 118
    .line 119
    invoke-direct {p0, v0}, Lru/rustore/sdk/pay/internal/ad$j;-><init>(Lru/rustore/sdk/pay/internal/wt;)V

    .line 120
    .line 121
    .line 122
    goto :goto_1

    .line 123
    :sswitch_6
    const-string v0, "form_client-validation-error-cardholder"

    .line 124
    .line 125
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 126
    .line 127
    .line 128
    move-result p0

    .line 129
    if-nez p0, :cond_6

    .line 130
    .line 131
    goto :goto_0

    .line 132
    :cond_6
    new-instance p0, Lru/rustore/sdk/pay/internal/ad$j;

    .line 133
    .line 134
    sget-object v0, Lru/rustore/sdk/pay/internal/wt;->e:Lru/rustore/sdk/pay/internal/wt;

    .line 135
    .line 136
    invoke-direct {p0, v0}, Lru/rustore/sdk/pay/internal/ad$j;-><init>(Lru/rustore/sdk/pay/internal/wt;)V

    .line 137
    .line 138
    .line 139
    goto :goto_1

    .line 140
    :cond_7
    :goto_0
    sget-object p0, Lru/rustore/sdk/pay/internal/ad$i;->a:Lru/rustore/sdk/pay/internal/ad$i;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 141
    .line 142
    goto :goto_1

    .line 143
    :catchall_0
    move-exception p0

    .line 144
    invoke-static {p0}, Lkotlin/LazyKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 145
    .line 146
    .line 147
    move-result-object p0

    .line 148
    :goto_1
    invoke-static {p0}, Lkotlin/Result;->exceptionOrNull-impl(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    if-nez v0, :cond_8

    .line 153
    .line 154
    goto :goto_2

    .line 155
    :cond_8
    sget-object p0, Lru/rustore/sdk/pay/internal/ad$i;->a:Lru/rustore/sdk/pay/internal/ad$i;

    .line 156
    .line 157
    :goto_2
    check-cast p0, Lru/rustore/sdk/pay/internal/ad;

    .line 158
    .line 159
    return-object p0

    .line 160
    nop

    .line 161
    :sswitch_data_0
    .sparse-switch
        -0x7e4d6932 -> :sswitch_6
        -0x679b076f -> :sswitch_5
        -0x12f11e65 -> :sswitch_4
        0x33e8f6fb -> :sswitch_3
        0x38591a83 -> :sswitch_2
        0x60ce8e5b -> :sswitch_1
        0x743a3f40 -> :sswitch_0
    .end sparse-switch
.end method
