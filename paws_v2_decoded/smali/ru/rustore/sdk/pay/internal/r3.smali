.class public final Lru/rustore/sdk/pay/internal/r3;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final a:Lru/rustore/sdk/pay/internal/r9;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/r9;)V
    .locals 1

    .line 1
    const-string v0, "logger"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/r3;->a:Lru/rustore/sdk/pay/internal/r9;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a(Lru/rustore/sdk/pay/internal/p3;)Lru/rustore/sdk/pay/internal/q3;
    .locals 4

    .line 1
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/p3;->c:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    if-eqz v0, :cond_6

    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    sparse-switch v1, :sswitch_data_0

    .line 20
    .line 21
    .line 22
    goto :goto_1

    .line 23
    :sswitch_0
    const-string v1, "MAX_DISCOUNT"

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-nez v0, :cond_1

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_1
    sget-object p1, Lru/rustore/sdk/pay/internal/q3;->b:Lru/rustore/sdk/pay/internal/q3;

    .line 33
    .line 34
    return-object p1

    .line 35
    :sswitch_1
    const-string v1, "DISABLED"

    .line 36
    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-nez v0, :cond_2

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_2
    sget-object p1, Lru/rustore/sdk/pay/internal/q3;->e:Lru/rustore/sdk/pay/internal/q3;

    .line 45
    .line 46
    return-object p1

    .line 47
    :sswitch_2
    const-string v1, "MIN_PRICE"

    .line 48
    .line 49
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    if-nez v0, :cond_3

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_3
    sget-object p1, Lru/rustore/sdk/pay/internal/q3;->c:Lru/rustore/sdk/pay/internal/q3;

    .line 57
    .line 58
    return-object p1

    .line 59
    :sswitch_3
    const-string v1, "NO_BONUSES"

    .line 60
    .line 61
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    if-nez v0, :cond_4

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_4
    sget-object p1, Lru/rustore/sdk/pay/internal/q3;->a:Lru/rustore/sdk/pay/internal/q3;

    .line 69
    .line 70
    return-object p1

    .line 71
    :sswitch_4
    const-string v1, "SUBSCRIPTION"

    .line 72
    .line 73
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    if-nez v0, :cond_5

    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_5
    sget-object p1, Lru/rustore/sdk/pay/internal/q3;->d:Lru/rustore/sdk/pay/internal/q3;

    .line 81
    .line 82
    return-object p1

    .line 83
    :cond_6
    :goto_1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/r3;->a:Lru/rustore/sdk/pay/internal/r9;

    .line 84
    .line 85
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 86
    .line 87
    new-instance v2, Ljava/lang/StringBuilder;

    .line 88
    .line 89
    const-string v3, "Unknown bonuses lockReason \""

    .line 90
    .line 91
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    iget-object v3, p1, Lru/rustore/sdk/pay/internal/p3;->c:Ljava/lang/String;

    .line 95
    .line 96
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    const-string v3, "\" for state: "

    .line 100
    .line 101
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/p3;->b:Ljava/lang/String;

    .line 105
    .line 106
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    invoke-direct {v1, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 117
    .line 118
    .line 119
    iget-object p1, v0, Lru/rustore/sdk/pay/internal/r9;->a:Lׅ/f22;

    .line 120
    .line 121
    invoke-static {p1, v1}, Lׅ/f22;->В(Lׅ/f22;Ljava/lang/Throwable;)V

    .line 122
    .line 123
    .line 124
    sget-object p1, Lru/rustore/sdk/pay/internal/q3;->e:Lru/rustore/sdk/pay/internal/q3;

    .line 125
    .line 126
    return-object p1

    .line 127
    :sswitch_data_0
    .sparse-switch
        -0x618abee3 -> :sswitch_4
        -0x15547391 -> :sswitch_3
        -0x364a724 -> :sswitch_2
        0x3ecc2a7c -> :sswitch_1
        0x5c1299dc -> :sswitch_0
    .end sparse-switch
.end method

.method public final b(Lru/rustore/sdk/pay/internal/p3;)Lru/rustore/sdk/pay/internal/n3;
    .locals 6

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    sget-object p1, Lru/rustore/sdk/pay/internal/n3$c;->a:Lru/rustore/sdk/pay/internal/n3$c;

    .line 4
    .line 5
    return-object p1

    .line 6
    :cond_0
    iget v0, p1, Lru/rustore/sdk/pay/internal/p3;->a:I

    .line 7
    .line 8
    iget v1, p1, Lru/rustore/sdk/pay/internal/p3;->e:I

    .line 9
    .line 10
    iget v2, p1, Lru/rustore/sdk/pay/internal/p3;->d:I

    .line 11
    .line 12
    iget-object v3, p1, Lru/rustore/sdk/pay/internal/p3;->b:Ljava/lang/String;

    .line 13
    .line 14
    sget-object v4, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 15
    .line 16
    invoke-virtual {v3, v4}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 21
    .line 22
    .line 23
    move-result v4

    .line 24
    const v5, -0x4437974b

    .line 25
    .line 26
    .line 27
    if-eq v4, v5, :cond_6

    .line 28
    .line 29
    const v5, -0x1b5f8e71

    .line 30
    .line 31
    .line 32
    if-eq v4, v5, :cond_5

    .line 33
    .line 34
    const v5, 0x74075d4

    .line 35
    .line 36
    .line 37
    if-eq v4, v5, :cond_3

    .line 38
    .line 39
    const v5, 0x3a8fa3ba

    .line 40
    .line 41
    .line 42
    if-eq v4, v5, :cond_1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    const-string v4, "ACCRUAL_LOCKED"

    .line 46
    .line 47
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    if-nez v3, :cond_2

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_2
    new-instance v3, Lru/rustore/sdk/pay/internal/n3$b;

    .line 55
    .line 56
    invoke-virtual {p0, p1}, Lru/rustore/sdk/pay/internal/r3;->a(Lru/rustore/sdk/pay/internal/p3;)Lru/rustore/sdk/pay/internal/q3;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-direct {v3, v0, v1, v2, p1}, Lru/rustore/sdk/pay/internal/n3$b;-><init>(IIILru/rustore/sdk/pay/internal/q3;)V

    .line 61
    .line 62
    .line 63
    return-object v3

    .line 64
    :cond_3
    const-string v4, "WITHDRAWAL_LOCKED"

    .line 65
    .line 66
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v3

    .line 70
    if-nez v3, :cond_4

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_4
    new-instance v3, Lru/rustore/sdk/pay/internal/n3$e;

    .line 74
    .line 75
    invoke-virtual {p0, p1}, Lru/rustore/sdk/pay/internal/r3;->a(Lru/rustore/sdk/pay/internal/p3;)Lru/rustore/sdk/pay/internal/q3;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    invoke-direct {v3, v0, v1, v2, p1}, Lru/rustore/sdk/pay/internal/n3$e;-><init>(IIILru/rustore/sdk/pay/internal/q3;)V

    .line 80
    .line 81
    .line 82
    return-object v3

    .line 83
    :cond_5
    const-string v1, "ACCRUAL"

    .line 84
    .line 85
    invoke-virtual {v3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result v1

    .line 89
    if-eqz v1, :cond_7

    .line 90
    .line 91
    new-instance v1, Lru/rustore/sdk/pay/internal/n3$a;

    .line 92
    .line 93
    iget p1, p1, Lru/rustore/sdk/pay/internal/p3;->f:I

    .line 94
    .line 95
    invoke-direct {v1, v0, p1, v2}, Lru/rustore/sdk/pay/internal/n3$a;-><init>(III)V

    .line 96
    .line 97
    .line 98
    return-object v1

    .line 99
    :cond_6
    const-string p1, "WITHDRAWAL"

    .line 100
    .line 101
    invoke-virtual {v3, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result p1

    .line 105
    if-nez p1, :cond_8

    .line 106
    .line 107
    :cond_7
    :goto_0
    sget-object p1, Lru/rustore/sdk/pay/internal/n3$c;->a:Lru/rustore/sdk/pay/internal/n3$c;

    .line 108
    .line 109
    return-object p1

    .line 110
    :cond_8
    new-instance p1, Lru/rustore/sdk/pay/internal/n3$d;

    .line 111
    .line 112
    invoke-direct {p1, v0, v1, v2}, Lru/rustore/sdk/pay/internal/n3$d;-><init>(III)V

    .line 113
    .line 114
    .line 115
    return-object p1
.end method
