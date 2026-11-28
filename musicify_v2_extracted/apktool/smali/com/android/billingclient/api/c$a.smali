.class public final Lcom/android/billingclient/api/c$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/android/billingclient/api/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public a:Ljava/util/ArrayList;

.field public b:Lcom/android/billingclient/api/c$c$a;


# virtual methods
.method public final a()Lcom/android/billingclient/api/c;
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    iget-object v2, p0, Lcom/android/billingclient/api/c$a;->a:Ljava/util/ArrayList;

    .line 4
    .line 5
    if-eqz v2, :cond_a

    .line 6
    .line 7
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-nez v2, :cond_a

    .line 12
    .line 13
    iget-object v2, p0, Lcom/android/billingclient/api/c$a;->a:Ljava/util/ArrayList;

    .line 14
    .line 15
    if-nez v2, :cond_0

    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_0
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    if-eqz v3, :cond_2

    .line 27
    .line 28
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    check-cast v3, Lcom/android/billingclient/api/c$b;

    .line 33
    .line 34
    if-eqz v3, :cond_1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 38
    .line 39
    const-string v0, "ProductDetailsParams cannot be null."

    .line 40
    .line 41
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    throw p0

    .line 45
    :cond_2
    :goto_1
    new-instance v2, Lcom/android/billingclient/api/c;

    .line 46
    .line 47
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 48
    .line 49
    .line 50
    iget-object v3, p0, Lcom/android/billingclient/api/c$a;->a:Ljava/util/ArrayList;

    .line 51
    .line 52
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    check-cast v3, Lcom/android/billingclient/api/c$b;

    .line 57
    .line 58
    iget-object v3, v3, Lcom/android/billingclient/api/c$b;->a:Lcom/android/billingclient/api/e;

    .line 59
    .line 60
    iget-object v3, v3, Lcom/android/billingclient/api/e;->b:Lorg/json/JSONObject;

    .line 61
    .line 62
    const-string v4, "packageName"

    .line 63
    .line 64
    invoke-virtual {v3, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    invoke-virtual {v3}, Ljava/lang/String;->isEmpty()Z

    .line 69
    .line 70
    .line 71
    move-result v3

    .line 72
    xor-int/2addr v3, v0

    .line 73
    iput-boolean v3, v2, Lcom/android/billingclient/api/c;->a:Z

    .line 74
    .line 75
    iget-object v3, p0, Lcom/android/billingclient/api/c$a;->b:Lcom/android/billingclient/api/c$c$a;

    .line 76
    .line 77
    iget-object v4, v3, Lcom/android/billingclient/api/c$c$a;->a:Ljava/lang/String;

    .line 78
    .line 79
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 80
    .line 81
    .line 82
    move-result v4

    .line 83
    const/4 v5, 0x0

    .line 84
    if-eqz v4, :cond_4

    .line 85
    .line 86
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 87
    .line 88
    .line 89
    move-result v4

    .line 90
    if-nez v4, :cond_3

    .line 91
    .line 92
    goto :goto_2

    .line 93
    :cond_3
    move v0, v1

    .line 94
    :cond_4
    :goto_2
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 95
    .line 96
    .line 97
    move-result v1

    .line 98
    if-eqz v0, :cond_6

    .line 99
    .line 100
    if-eqz v1, :cond_5

    .line 101
    .line 102
    goto :goto_3

    .line 103
    :cond_5
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 104
    .line 105
    const-string v0, "Please provide Old SKU purchase information(token/id) or original external transaction id, not both."

    .line 106
    .line 107
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    throw p0

    .line 111
    :cond_6
    :goto_3
    iget-boolean v4, v3, Lcom/android/billingclient/api/c$c$a;->b:Z

    .line 112
    .line 113
    if-nez v4, :cond_8

    .line 114
    .line 115
    if-nez v0, :cond_8

    .line 116
    .line 117
    if-nez v1, :cond_7

    .line 118
    .line 119
    goto :goto_4

    .line 120
    :cond_7
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 121
    .line 122
    const-string v0, "Old SKU purchase information(token/id) or original external transaction id must be provided."

    .line 123
    .line 124
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    throw p0

    .line 128
    :cond_8
    :goto_4
    new-instance v0, Lcom/android/billingclient/api/c$c;

    .line 129
    .line 130
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 131
    .line 132
    .line 133
    iget-object v1, v3, Lcom/android/billingclient/api/c$c$a;->a:Ljava/lang/String;

    .line 134
    .line 135
    iput-object v1, v0, Lcom/android/billingclient/api/c$c;->a:Ljava/lang/String;

    .line 136
    .line 137
    iget v1, v3, Lcom/android/billingclient/api/c$c$a;->c:I

    .line 138
    .line 139
    iput v1, v0, Lcom/android/billingclient/api/c$c;->b:I

    .line 140
    .line 141
    iput-object v0, v2, Lcom/android/billingclient/api/c;->b:Lcom/android/billingclient/api/c$c;

    .line 142
    .line 143
    new-instance v0, Ljava/util/ArrayList;

    .line 144
    .line 145
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 146
    .line 147
    .line 148
    iput-object v0, v2, Lcom/android/billingclient/api/c;->d:Ljava/util/ArrayList;

    .line 149
    .line 150
    iget-object p0, p0, Lcom/android/billingclient/api/c$a;->a:Ljava/util/ArrayList;

    .line 151
    .line 152
    if-eqz p0, :cond_9

    .line 153
    .line 154
    invoke-static {p0}, Lcom/google/android/gms/internal/play_billing/D;->y(Ljava/util/List;)Lcom/google/android/gms/internal/play_billing/D;

    .line 155
    .line 156
    .line 157
    move-result-object p0

    .line 158
    goto :goto_5

    .line 159
    :cond_9
    sget-object p0, Lcom/google/android/gms/internal/play_billing/D;->b:Lcom/google/android/gms/internal/play_billing/A;

    .line 160
    .line 161
    sget-object p0, Lcom/google/android/gms/internal/play_billing/J;->e:Lcom/google/android/gms/internal/play_billing/J;

    .line 162
    .line 163
    :goto_5
    iput-object p0, v2, Lcom/android/billingclient/api/c;->c:Lcom/google/android/gms/internal/play_billing/D;

    .line 164
    .line 165
    return-object v2

    .line 166
    :cond_a
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 167
    .line 168
    const-string v0, "Details of the products must be provided."

    .line 169
    .line 170
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    throw p0
.end method
