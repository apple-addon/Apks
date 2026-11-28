.class public final Lru/rustore/sdk/pay/internal/cr;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final a:Lru/rustore/sdk/pay/internal/l5;

.field public final b:Lru/rustore/sdk/pay/internal/r9;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/l5;Lru/rustore/sdk/pay/internal/r9;)V
    .locals 1

    .line 1
    const-string v0, "currencyFormatter"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "logger"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/cr;->a:Lru/rustore/sdk/pay/internal/l5;

    .line 15
    .line 16
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/cr;->b:Lru/rustore/sdk/pay/internal/r9;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final a(Ljava/util/ArrayList;)Ljava/util/ArrayList;
    .locals 8

    .line 1
    const-string v0, "tariffs"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x0

    .line 17
    :cond_0
    :goto_0
    if-ge v3, v1, :cond_1

    .line 18
    .line 19
    invoke-virtual {p1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    add-int/lit8 v3, v3, 0x1

    .line 24
    .line 25
    move-object v5, v4

    .line 26
    check-cast v5, Lru/rustore/sdk/pay/internal/yq;

    .line 27
    .line 28
    instance-of v5, v5, Lru/rustore/sdk/pay/internal/yq$d;

    .line 29
    .line 30
    if-nez v5, :cond_0

    .line 31
    .line 32
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    new-instance p1, Ljava/util/ArrayList;

    .line 37
    .line 38
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->x(Ljava/lang/Iterable;)I

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    invoke-direct {p1, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    :goto_1
    if-ge v2, v1, :cond_6

    .line 50
    .line 51
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    add-int/lit8 v2, v2, 0x1

    .line 56
    .line 57
    check-cast v3, Lru/rustore/sdk/pay/internal/yq;

    .line 58
    .line 59
    instance-of v4, v3, Lru/rustore/sdk/pay/internal/yq$a;

    .line 60
    .line 61
    if-eqz v4, :cond_2

    .line 62
    .line 63
    new-instance v4, Lru/rustore/sdk/pay/internal/br$a;

    .line 64
    .line 65
    iget-object v5, p0, Lru/rustore/sdk/pay/internal/cr;->a:Lru/rustore/sdk/pay/internal/l5;

    .line 66
    .line 67
    check-cast v3, Lru/rustore/sdk/pay/internal/yq$a;

    .line 68
    .line 69
    iget-object v6, v3, Lru/rustore/sdk/pay/internal/yq$a;->a:Lru/rustore/sdk/pay/model/Price;

    .line 70
    .line 71
    invoke-virtual {v6}, Lru/rustore/sdk/pay/model/Price;->getValue()I

    .line 72
    .line 73
    .line 74
    move-result v6

    .line 75
    int-to-long v6, v6

    .line 76
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 77
    .line 78
    .line 79
    invoke-static {v6, v7}, Lru/rustore/sdk/pay/internal/l5;->a(J)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v5

    .line 83
    iget-object v3, v3, Lru/rustore/sdk/pay/internal/yq$a;->b:Lru/rustore/sdk/pay/internal/vq;

    .line 84
    .line 85
    invoke-direct {v4, v5, v3}, Lru/rustore/sdk/pay/internal/br$a;-><init>(Ljava/lang/String;Lru/rustore/sdk/pay/internal/vq;)V

    .line 86
    .line 87
    .line 88
    goto :goto_2

    .line 89
    :cond_2
    instance-of v4, v3, Lru/rustore/sdk/pay/internal/yq$c;

    .line 90
    .line 91
    if-eqz v4, :cond_3

    .line 92
    .line 93
    new-instance v4, Lru/rustore/sdk/pay/internal/br$c;

    .line 94
    .line 95
    iget-object v5, p0, Lru/rustore/sdk/pay/internal/cr;->a:Lru/rustore/sdk/pay/internal/l5;

    .line 96
    .line 97
    check-cast v3, Lru/rustore/sdk/pay/internal/yq$c;

    .line 98
    .line 99
    iget-object v6, v3, Lru/rustore/sdk/pay/internal/yq$c;->a:Lru/rustore/sdk/pay/model/Price;

    .line 100
    .line 101
    invoke-virtual {v6}, Lru/rustore/sdk/pay/model/Price;->getValue()I

    .line 102
    .line 103
    .line 104
    move-result v6

    .line 105
    int-to-long v6, v6

    .line 106
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 107
    .line 108
    .line 109
    invoke-static {v6, v7}, Lru/rustore/sdk/pay/internal/l5;->a(J)Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v5

    .line 113
    iget-object v3, v3, Lru/rustore/sdk/pay/internal/yq$c;->b:Lru/rustore/sdk/pay/internal/vq;

    .line 114
    .line 115
    invoke-direct {v4, v5, v3}, Lru/rustore/sdk/pay/internal/br$c;-><init>(Ljava/lang/String;Lru/rustore/sdk/pay/internal/vq;)V

    .line 116
    .line 117
    .line 118
    goto :goto_2

    .line 119
    :cond_3
    instance-of v4, v3, Lru/rustore/sdk/pay/internal/yq$b;

    .line 120
    .line 121
    if-eqz v4, :cond_4

    .line 122
    .line 123
    new-instance v4, Lru/rustore/sdk/pay/internal/br$b;

    .line 124
    .line 125
    iget-object v5, p0, Lru/rustore/sdk/pay/internal/cr;->a:Lru/rustore/sdk/pay/internal/l5;

    .line 126
    .line 127
    check-cast v3, Lru/rustore/sdk/pay/internal/yq$b;

    .line 128
    .line 129
    iget-object v6, v3, Lru/rustore/sdk/pay/internal/yq$b;->a:Lru/rustore/sdk/pay/model/Price;

    .line 130
    .line 131
    invoke-virtual {v6}, Lru/rustore/sdk/pay/model/Price;->getValue()I

    .line 132
    .line 133
    .line 134
    move-result v6

    .line 135
    int-to-long v6, v6

    .line 136
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 137
    .line 138
    .line 139
    invoke-static {v6, v7}, Lru/rustore/sdk/pay/internal/l5;->a(J)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v5

    .line 143
    iget-object v3, v3, Lru/rustore/sdk/pay/internal/yq$b;->b:Lru/rustore/sdk/pay/internal/vq;

    .line 144
    .line 145
    invoke-direct {v4, v5, v3}, Lru/rustore/sdk/pay/internal/br$b;-><init>(Ljava/lang/String;Lru/rustore/sdk/pay/internal/vq;)V

    .line 146
    .line 147
    .line 148
    :goto_2
    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    goto :goto_1

    .line 152
    :cond_4
    instance-of p1, v3, Lru/rustore/sdk/pay/internal/yq$d;

    .line 153
    .line 154
    if-eqz p1, :cond_5

    .line 155
    .line 156
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 157
    .line 158
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    const-string v1, "unsupported tariff type: "

    .line 167
    .line 168
    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/cr;->b:Lru/rustore/sdk/pay/internal/r9;

    .line 176
    .line 177
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 178
    .line 179
    .line 180
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/r9;->a:Lׅ/f22;

    .line 181
    .line 182
    invoke-static {v0, p1}, Lׅ/f22;->В(Lׅ/f22;Ljava/lang/Throwable;)V

    .line 183
    .line 184
    .line 185
    throw p1

    .line 186
    :cond_5
    new-instance p1, Lׅ/zm;

    .line 187
    .line 188
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 189
    .line 190
    .line 191
    throw p1

    .line 192
    :cond_6
    return-object p1
.end method
