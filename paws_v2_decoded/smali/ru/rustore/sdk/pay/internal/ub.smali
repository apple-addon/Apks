.class public final Lru/rustore/sdk/pay/internal/ub;
.super Lׅ/ta1;
.source "_"


# instance fields
.field public final a:Lru/rustore/sdk/pay/internal/bc;

.field public final b:Lru/rustore/sdk/pay/internal/cc;

.field public final c:Lׅ/m9;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/bc;Lru/rustore/sdk/pay/internal/cc;)V
    .locals 1

    .line 1
    const-string v0, "onNewCardClick"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "onMethodClick"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lׅ/ta1;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/ub;->a:Lru/rustore/sdk/pay/internal/bc;

    .line 15
    .line 16
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/ub;->b:Lru/rustore/sdk/pay/internal/cc;

    .line 17
    .line 18
    new-instance p1, Lru/rustore/sdk/pay/internal/at;

    .line 19
    .line 20
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 21
    .line 22
    .line 23
    new-instance p2, Lׅ/m9;

    .line 24
    .line 25
    invoke-direct {p2, p0, p1}, Lׅ/m9;-><init>(Lׅ/ta1;Lׅ/st;)V

    .line 26
    .line 27
    .line 28
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/ub;->c:Lׅ/m9;

    .line 29
    .line 30
    return-void
.end method


# virtual methods
.method public final a(I)Z
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    sub-int/2addr p1, v0

    .line 3
    if-ltz p1, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/ub;->c:Lׅ/m9;

    .line 6
    .line 7
    iget-object v1, v1, Lׅ/m9;->Х:Ljava/util/List;

    .line 8
    .line 9
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Lru/rustore/sdk/pay/internal/zs;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    :goto_0
    instance-of v1, p1, Lru/rustore/sdk/pay/internal/zs$b;

    .line 18
    .line 19
    if-nez v1, :cond_3

    .line 20
    .line 21
    instance-of v1, p1, Lru/rustore/sdk/pay/internal/zs$a;

    .line 22
    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    move-object v2, p1

    .line 26
    check-cast v2, Lru/rustore/sdk/pay/internal/zs$a;

    .line 27
    .line 28
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/zs$a;->a:Lru/rustore/sdk/pay/internal/qb;

    .line 29
    .line 30
    instance-of v2, v2, Lru/rustore/sdk/pay/internal/qb$a;

    .line 31
    .line 32
    if-nez v2, :cond_3

    .line 33
    .line 34
    :cond_1
    if-eqz v1, :cond_2

    .line 35
    .line 36
    check-cast p1, Lru/rustore/sdk/pay/internal/zs$a;

    .line 37
    .line 38
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/zs$a;->a:Lru/rustore/sdk/pay/internal/qb;

    .line 39
    .line 40
    instance-of p1, p1, Lru/rustore/sdk/pay/internal/qb$e;

    .line 41
    .line 42
    if-eqz p1, :cond_2

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_2
    const/4 p1, 0x0

    .line 46
    return p1

    .line 47
    :cond_3
    :goto_1
    return v0
.end method

.method public final getItemCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/ub;->c:Lׅ/m9;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/m9;->Х:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public final getItemViewType(I)I
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/ub;->c:Lׅ/m9;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/m9;->Х:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lru/rustore/sdk/pay/internal/zs;

    .line 10
    .line 11
    sget-object v0, Lru/rustore/sdk/pay/internal/zs$b;->a:Lru/rustore/sdk/pay/internal/zs$b;

    .line 12
    .line 13
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    const/4 p1, 0x0

    .line 20
    return p1

    .line 21
    :cond_0
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/zs$a;

    .line 22
    .line 23
    if-eqz v0, :cond_a

    .line 24
    .line 25
    check-cast p1, Lru/rustore/sdk/pay/internal/zs$a;

    .line 26
    .line 27
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/zs$a;->a:Lru/rustore/sdk/pay/internal/qb;

    .line 28
    .line 29
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/qb$g;

    .line 30
    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    const/4 p1, 0x2

    .line 34
    return p1

    .line 35
    :cond_1
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/qb$e;

    .line 36
    .line 37
    if-eqz v0, :cond_2

    .line 38
    .line 39
    const/4 p1, 0x1

    .line 40
    return p1

    .line 41
    :cond_2
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/qb$f;

    .line 42
    .line 43
    if-eqz v0, :cond_3

    .line 44
    .line 45
    const/4 p1, 0x3

    .line 46
    return p1

    .line 47
    :cond_3
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/qb$b;

    .line 48
    .line 49
    if-eqz v0, :cond_4

    .line 50
    .line 51
    const/4 p1, 0x4

    .line 52
    return p1

    .line 53
    :cond_4
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/qb$h;

    .line 54
    .line 55
    if-eqz v0, :cond_5

    .line 56
    .line 57
    const/4 p1, 0x5

    .line 58
    return p1

    .line 59
    :cond_5
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/qb$a;

    .line 60
    .line 61
    if-eqz v0, :cond_6

    .line 62
    .line 63
    const/4 p1, 0x6

    .line 64
    return p1

    .line 65
    :cond_6
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/qb$c;

    .line 66
    .line 67
    if-nez v0, :cond_9

    .line 68
    .line 69
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/qb$d;

    .line 70
    .line 71
    if-nez v0, :cond_8

    .line 72
    .line 73
    instance-of p1, p1, Lru/rustore/sdk/pay/internal/qb$i;

    .line 74
    .line 75
    if-eqz p1, :cond_7

    .line 76
    .line 77
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 78
    .line 79
    const-string v0, "Unsupported payment method"

    .line 80
    .line 81
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    throw p1

    .line 85
    :cond_7
    new-instance p1, Lׅ/zm;

    .line 86
    .line 87
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 88
    .line 89
    .line 90
    throw p1

    .line 91
    :cond_8
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 92
    .line 93
    const-string v0, "Psp binding is not expected as payment method with selection"

    .line 94
    .line 95
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    throw p1

    .line 99
    :cond_9
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 100
    .line 101
    const-string v0, "New card is not expected as payment method with selection"

    .line 102
    .line 103
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    throw p1

    .line 107
    :cond_a
    new-instance p1, Lׅ/zm;

    .line 108
    .line 109
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 110
    .line 111
    .line 112
    throw p1
.end method

.method public final onBindViewHolder(Lׅ/gb1;I)V
    .locals 4

    .line 1
    const-string v0, "holder"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/ub;->c:Lׅ/m9;

    .line 7
    .line 8
    iget-object v0, v0, Lׅ/m9;->Х:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {v0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Lru/rustore/sdk/pay/internal/zs;

    .line 15
    .line 16
    instance-of v1, p1, Lru/rustore/sdk/pay/internal/pn;

    .line 17
    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/zs$a;

    .line 21
    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    move-object v1, v0

    .line 25
    check-cast v1, Lru/rustore/sdk/pay/internal/zs$a;

    .line 26
    .line 27
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/zs$a;->a:Lru/rustore/sdk/pay/internal/qb;

    .line 28
    .line 29
    instance-of v3, v2, Lru/rustore/sdk/pay/internal/qb$e;

    .line 30
    .line 31
    if-eqz v3, :cond_0

    .line 32
    .line 33
    check-cast p1, Lru/rustore/sdk/pay/internal/pn;

    .line 34
    .line 35
    check-cast v2, Lru/rustore/sdk/pay/internal/qb$e;

    .line 36
    .line 37
    iget-boolean p2, v1, Lru/rustore/sdk/pay/internal/zs$a;->b:Z

    .line 38
    .line 39
    invoke-virtual {p1, v2, p2}, Lru/rustore/sdk/pay/internal/pn;->a(Lru/rustore/sdk/pay/internal/qb$e;Z)V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :cond_0
    instance-of v1, p1, Lru/rustore/sdk/pay/internal/yn;

    .line 44
    .line 45
    if-eqz v1, :cond_1

    .line 46
    .line 47
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/zs$a;

    .line 48
    .line 49
    if-eqz v1, :cond_1

    .line 50
    .line 51
    move-object v1, v0

    .line 52
    check-cast v1, Lru/rustore/sdk/pay/internal/zs$a;

    .line 53
    .line 54
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/zs$a;->a:Lru/rustore/sdk/pay/internal/qb;

    .line 55
    .line 56
    instance-of v3, v2, Lru/rustore/sdk/pay/internal/qb$g;

    .line 57
    .line 58
    if-eqz v3, :cond_1

    .line 59
    .line 60
    check-cast p1, Lru/rustore/sdk/pay/internal/yn;

    .line 61
    .line 62
    check-cast v2, Lru/rustore/sdk/pay/internal/qb$g;

    .line 63
    .line 64
    iget-boolean v0, v1, Lru/rustore/sdk/pay/internal/zs$a;->b:Z

    .line 65
    .line 66
    invoke-virtual {p0, p2}, Lru/rustore/sdk/pay/internal/ub;->a(I)Z

    .line 67
    .line 68
    .line 69
    move-result p2

    .line 70
    invoke-virtual {p1, v2, v0, p2}, Lru/rustore/sdk/pay/internal/yn;->a(Lru/rustore/sdk/pay/internal/qb$g;ZZ)V

    .line 71
    .line 72
    .line 73
    return-void

    .line 74
    :cond_1
    instance-of v1, p1, Lru/rustore/sdk/pay/internal/sn;

    .line 75
    .line 76
    if-eqz v1, :cond_2

    .line 77
    .line 78
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/zs$a;

    .line 79
    .line 80
    if-eqz v1, :cond_2

    .line 81
    .line 82
    move-object v1, v0

    .line 83
    check-cast v1, Lru/rustore/sdk/pay/internal/zs$a;

    .line 84
    .line 85
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/zs$a;->a:Lru/rustore/sdk/pay/internal/qb;

    .line 86
    .line 87
    instance-of v3, v2, Lru/rustore/sdk/pay/internal/qb$f;

    .line 88
    .line 89
    if-eqz v3, :cond_2

    .line 90
    .line 91
    check-cast p1, Lru/rustore/sdk/pay/internal/sn;

    .line 92
    .line 93
    check-cast v2, Lru/rustore/sdk/pay/internal/qb$f;

    .line 94
    .line 95
    iget-boolean p2, v1, Lru/rustore/sdk/pay/internal/zs$a;->b:Z

    .line 96
    .line 97
    iget-boolean v0, v1, Lru/rustore/sdk/pay/internal/zs$a;->c:Z

    .line 98
    .line 99
    invoke-virtual {p1, v2, p2, v0}, Lru/rustore/sdk/pay/internal/sn;->a(Lru/rustore/sdk/pay/internal/qb$f;ZZ)V

    .line 100
    .line 101
    .line 102
    return-void

    .line 103
    :cond_2
    instance-of v1, p1, Lru/rustore/sdk/pay/internal/d9;

    .line 104
    .line 105
    if-eqz v1, :cond_3

    .line 106
    .line 107
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/zs$a;

    .line 108
    .line 109
    if-eqz v1, :cond_3

    .line 110
    .line 111
    move-object v1, v0

    .line 112
    check-cast v1, Lru/rustore/sdk/pay/internal/zs$a;

    .line 113
    .line 114
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/zs$a;->a:Lru/rustore/sdk/pay/internal/qb;

    .line 115
    .line 116
    instance-of v3, v2, Lru/rustore/sdk/pay/internal/qb$b;

    .line 117
    .line 118
    if-eqz v3, :cond_3

    .line 119
    .line 120
    check-cast p1, Lru/rustore/sdk/pay/internal/d9;

    .line 121
    .line 122
    check-cast v2, Lru/rustore/sdk/pay/internal/qb$b;

    .line 123
    .line 124
    iget-boolean p2, v1, Lru/rustore/sdk/pay/internal/zs$a;->b:Z

    .line 125
    .line 126
    invoke-virtual {p1, v2, p2}, Lru/rustore/sdk/pay/internal/d9;->a(Lru/rustore/sdk/pay/internal/qb$b;Z)V

    .line 127
    .line 128
    .line 129
    return-void

    .line 130
    :cond_3
    instance-of v1, p1, Lru/rustore/sdk/pay/internal/un;

    .line 131
    .line 132
    if-eqz v1, :cond_4

    .line 133
    .line 134
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/zs$a;

    .line 135
    .line 136
    if-eqz v1, :cond_4

    .line 137
    .line 138
    move-object v1, v0

    .line 139
    check-cast v1, Lru/rustore/sdk/pay/internal/zs$a;

    .line 140
    .line 141
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/zs$a;->a:Lru/rustore/sdk/pay/internal/qb;

    .line 142
    .line 143
    instance-of v3, v2, Lru/rustore/sdk/pay/internal/qb$h;

    .line 144
    .line 145
    if-eqz v3, :cond_4

    .line 146
    .line 147
    check-cast p1, Lru/rustore/sdk/pay/internal/un;

    .line 148
    .line 149
    check-cast v2, Lru/rustore/sdk/pay/internal/qb$h;

    .line 150
    .line 151
    iget-boolean v0, v1, Lru/rustore/sdk/pay/internal/zs$a;->b:Z

    .line 152
    .line 153
    invoke-virtual {p0, p2}, Lru/rustore/sdk/pay/internal/ub;->a(I)Z

    .line 154
    .line 155
    .line 156
    move-result p2

    .line 157
    invoke-virtual {p1, v2, v0, p2}, Lru/rustore/sdk/pay/internal/un;->a(Lru/rustore/sdk/pay/internal/qb$h;ZZ)V

    .line 158
    .line 159
    .line 160
    return-void

    .line 161
    :cond_4
    instance-of p2, p1, Lru/rustore/sdk/pay/internal/q6;

    .line 162
    .line 163
    if-eqz p2, :cond_5

    .line 164
    .line 165
    instance-of p2, v0, Lru/rustore/sdk/pay/internal/zs$a;

    .line 166
    .line 167
    if-eqz p2, :cond_5

    .line 168
    .line 169
    check-cast v0, Lru/rustore/sdk/pay/internal/zs$a;

    .line 170
    .line 171
    iget-object p2, v0, Lru/rustore/sdk/pay/internal/zs$a;->a:Lru/rustore/sdk/pay/internal/qb;

    .line 172
    .line 173
    instance-of v1, p2, Lru/rustore/sdk/pay/internal/qb$a;

    .line 174
    .line 175
    if-eqz v1, :cond_5

    .line 176
    .line 177
    check-cast p1, Lru/rustore/sdk/pay/internal/q6;

    .line 178
    .line 179
    check-cast p2, Lru/rustore/sdk/pay/internal/qb$a;

    .line 180
    .line 181
    iget-boolean v0, v0, Lru/rustore/sdk/pay/internal/zs$a;->b:Z

    .line 182
    .line 183
    invoke-virtual {p1, p2, v0}, Lru/rustore/sdk/pay/internal/q6;->a(Lru/rustore/sdk/pay/internal/qb$a;Z)V

    .line 184
    .line 185
    .line 186
    :cond_5
    return-void
.end method

.method public final onCreateViewHolder(Landroid/view/ViewGroup;I)Lׅ/gb1;
    .locals 1

    .line 1
    const-string v0, "parent"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    packed-switch p2, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 10
    .line 11
    const-string p2, "Invalid view type"

    .line 12
    .line 13
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    throw p1

    .line 17
    :pswitch_0
    new-instance p2, Lru/rustore/sdk/pay/internal/q6;

    .line 18
    .line 19
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/ub;->b:Lru/rustore/sdk/pay/internal/cc;

    .line 20
    .line 21
    invoke-direct {p2, p1, v0}, Lru/rustore/sdk/pay/internal/q6;-><init>(Landroid/view/ViewGroup;Lru/rustore/sdk/pay/internal/cc;)V

    .line 22
    .line 23
    .line 24
    return-object p2

    .line 25
    :pswitch_1
    new-instance p2, Lru/rustore/sdk/pay/internal/un;

    .line 26
    .line 27
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/ub;->b:Lru/rustore/sdk/pay/internal/cc;

    .line 28
    .line 29
    invoke-direct {p2, p1, v0}, Lru/rustore/sdk/pay/internal/un;-><init>(Landroid/view/ViewGroup;Lru/rustore/sdk/pay/internal/cc;)V

    .line 30
    .line 31
    .line 32
    return-object p2

    .line 33
    :pswitch_2
    new-instance p2, Lru/rustore/sdk/pay/internal/d9;

    .line 34
    .line 35
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/ub;->b:Lru/rustore/sdk/pay/internal/cc;

    .line 36
    .line 37
    invoke-direct {p2, p1, v0}, Lru/rustore/sdk/pay/internal/d9;-><init>(Landroid/view/ViewGroup;Lru/rustore/sdk/pay/internal/cc;)V

    .line 38
    .line 39
    .line 40
    return-object p2

    .line 41
    :pswitch_3
    new-instance p2, Lru/rustore/sdk/pay/internal/sn;

    .line 42
    .line 43
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/ub;->b:Lru/rustore/sdk/pay/internal/cc;

    .line 44
    .line 45
    invoke-direct {p2, p1, v0}, Lru/rustore/sdk/pay/internal/sn;-><init>(Landroid/view/ViewGroup;Lru/rustore/sdk/pay/internal/cc;)V

    .line 46
    .line 47
    .line 48
    return-object p2

    .line 49
    :pswitch_4
    new-instance p2, Lru/rustore/sdk/pay/internal/yn;

    .line 50
    .line 51
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/ub;->b:Lru/rustore/sdk/pay/internal/cc;

    .line 52
    .line 53
    invoke-direct {p2, p1, v0}, Lru/rustore/sdk/pay/internal/yn;-><init>(Landroid/view/ViewGroup;Lru/rustore/sdk/pay/internal/cc;)V

    .line 54
    .line 55
    .line 56
    return-object p2

    .line 57
    :pswitch_5
    new-instance p2, Lru/rustore/sdk/pay/internal/pn;

    .line 58
    .line 59
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/ub;->b:Lru/rustore/sdk/pay/internal/cc;

    .line 60
    .line 61
    invoke-direct {p2, p1, v0}, Lru/rustore/sdk/pay/internal/pn;-><init>(Landroid/view/ViewGroup;Lru/rustore/sdk/pay/internal/cc;)V

    .line 62
    .line 63
    .line 64
    return-object p2

    .line 65
    :pswitch_6
    new-instance p2, Lru/rustore/sdk/pay/internal/o9;

    .line 66
    .line 67
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/ub;->a:Lru/rustore/sdk/pay/internal/bc;

    .line 68
    .line 69
    invoke-direct {p2, p1, v0}, Lru/rustore/sdk/pay/internal/o9;-><init>(Landroid/view/ViewGroup;Lru/rustore/sdk/pay/internal/bc;)V

    .line 70
    .line 71
    .line 72
    return-object p2

    .line 73
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
