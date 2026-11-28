.class public final Lru/rustore/sdk/pay/internal/wb;
.super Lׅ/ta1;
.source "_"


# instance fields
.field public final a:Lkotlin/jvm/internal/FunctionReferenceImpl;

.field public final b:Lׅ/m9;


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function1;)V
    .locals 1

    .line 1
    const-string v0, "onPaymentMethodClick"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lׅ/ta1;-><init>()V

    .line 7
    .line 8
    .line 9
    check-cast p1, Lkotlin/jvm/internal/FunctionReferenceImpl;

    .line 10
    .line 11
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/wb;->a:Lkotlin/jvm/internal/FunctionReferenceImpl;

    .line 12
    .line 13
    new-instance p1, Lru/rustore/sdk/pay/internal/sb;

    .line 14
    .line 15
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 16
    .line 17
    .line 18
    new-instance v0, Lׅ/m9;

    .line 19
    .line 20
    invoke-direct {v0, p0, p1}, Lׅ/m9;-><init>(Lׅ/ta1;Lׅ/st;)V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lru/rustore/sdk/pay/internal/wb;->b:Lׅ/m9;

    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public final getItemCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/wb;->b:Lׅ/m9;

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
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/wb;->b:Lׅ/m9;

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
    check-cast p1, Lru/rustore/sdk/pay/internal/ct;

    .line 10
    .line 11
    if-eqz p1, :cond_9

    .line 12
    .line 13
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/ct;->a:Lru/rustore/sdk/pay/internal/qb;

    .line 14
    .line 15
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/qb$c;

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    const/4 p1, 0x1

    .line 20
    return p1

    .line 21
    :cond_0
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/qb$e;

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    const/4 p1, 0x3

    .line 26
    return p1

    .line 27
    :cond_1
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/qb$g;

    .line 28
    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    const/4 p1, 0x2

    .line 32
    return p1

    .line 33
    :cond_2
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/qb$f;

    .line 34
    .line 35
    if-eqz v0, :cond_3

    .line 36
    .line 37
    const/4 p1, 0x4

    .line 38
    return p1

    .line 39
    :cond_3
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/qb$b;

    .line 40
    .line 41
    if-eqz v0, :cond_4

    .line 42
    .line 43
    const/4 p1, 0x5

    .line 44
    return p1

    .line 45
    :cond_4
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/qb$h;

    .line 46
    .line 47
    if-eqz v0, :cond_5

    .line 48
    .line 49
    const/4 p1, 0x6

    .line 50
    return p1

    .line 51
    :cond_5
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/qb$a;

    .line 52
    .line 53
    if-eqz v0, :cond_6

    .line 54
    .line 55
    const/4 p1, 0x7

    .line 56
    return p1

    .line 57
    :cond_6
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/qb$d;

    .line 58
    .line 59
    if-eqz v0, :cond_7

    .line 60
    .line 61
    const/16 p1, 0x8

    .line 62
    .line 63
    return p1

    .line 64
    :cond_7
    instance-of p1, p1, Lru/rustore/sdk/pay/internal/qb$i;

    .line 65
    .line 66
    if-eqz p1, :cond_8

    .line 67
    .line 68
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 69
    .line 70
    const-string v0, "Invalid payment method"

    .line 71
    .line 72
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    throw p1

    .line 76
    :cond_8
    new-instance p1, Lׅ/zm;

    .line 77
    .line 78
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 79
    .line 80
    .line 81
    throw p1

    .line 82
    :cond_9
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 83
    .line 84
    const-string v0, "Invalid payment method item"

    .line 85
    .line 86
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    throw p1
.end method

.method public final onBindViewHolder(Lׅ/gb1;I)V
    .locals 2

    .line 1
    const-string v0, "viewHolder"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/wb;->b:Lׅ/m9;

    .line 7
    .line 8
    iget-object v0, v0, Lׅ/m9;->Х:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {v0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    check-cast p2, Lru/rustore/sdk/pay/internal/ct;

    .line 15
    .line 16
    if-eqz p2, :cond_0

    .line 17
    .line 18
    iget-object v0, p2, Lru/rustore/sdk/pay/internal/ct;->a:Lru/rustore/sdk/pay/internal/qb;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v0, 0x0

    .line 22
    :goto_0
    instance-of v1, p1, Lru/rustore/sdk/pay/internal/zn;

    .line 23
    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/qb$g;

    .line 27
    .line 28
    if-eqz v1, :cond_1

    .line 29
    .line 30
    check-cast p1, Lru/rustore/sdk/pay/internal/zn;

    .line 31
    .line 32
    check-cast v0, Lru/rustore/sdk/pay/internal/qb$g;

    .line 33
    .line 34
    iget-boolean p2, p2, Lru/rustore/sdk/pay/internal/ct;->b:Z

    .line 35
    .line 36
    invoke-virtual {p1, v0, p2}, Lru/rustore/sdk/pay/internal/zn;->a(Lru/rustore/sdk/pay/internal/qb$g;Z)V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_1
    instance-of v1, p1, Lru/rustore/sdk/pay/internal/p9;

    .line 41
    .line 42
    if-eqz v1, :cond_2

    .line 43
    .line 44
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/qb$c;

    .line 45
    .line 46
    if-eqz v1, :cond_2

    .line 47
    .line 48
    check-cast p1, Lru/rustore/sdk/pay/internal/p9;

    .line 49
    .line 50
    check-cast v0, Lru/rustore/sdk/pay/internal/qb$c;

    .line 51
    .line 52
    iget-boolean p2, p2, Lru/rustore/sdk/pay/internal/ct;->b:Z

    .line 53
    .line 54
    invoke-virtual {p1, v0, p2}, Lru/rustore/sdk/pay/internal/p9;->a(Lru/rustore/sdk/pay/internal/qb$c;Z)V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :cond_2
    instance-of v1, p1, Lru/rustore/sdk/pay/internal/rn;

    .line 59
    .line 60
    if-eqz v1, :cond_3

    .line 61
    .line 62
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/qb$e;

    .line 63
    .line 64
    if-eqz v1, :cond_3

    .line 65
    .line 66
    check-cast p1, Lru/rustore/sdk/pay/internal/rn;

    .line 67
    .line 68
    check-cast v0, Lru/rustore/sdk/pay/internal/qb$e;

    .line 69
    .line 70
    iget-boolean p2, p2, Lru/rustore/sdk/pay/internal/ct;->b:Z

    .line 71
    .line 72
    invoke-virtual {p1, v0, p2}, Lru/rustore/sdk/pay/internal/rn;->a(Lru/rustore/sdk/pay/internal/qb$e;Z)V

    .line 73
    .line 74
    .line 75
    return-void

    .line 76
    :cond_3
    instance-of v1, p1, Lru/rustore/sdk/pay/internal/tn;

    .line 77
    .line 78
    if-eqz v1, :cond_4

    .line 79
    .line 80
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/qb$f;

    .line 81
    .line 82
    if-eqz v1, :cond_4

    .line 83
    .line 84
    check-cast p1, Lru/rustore/sdk/pay/internal/tn;

    .line 85
    .line 86
    check-cast v0, Lru/rustore/sdk/pay/internal/qb$f;

    .line 87
    .line 88
    iget-boolean v1, p2, Lru/rustore/sdk/pay/internal/ct;->b:Z

    .line 89
    .line 90
    iget-boolean p2, p2, Lru/rustore/sdk/pay/internal/ct;->c:Z

    .line 91
    .line 92
    invoke-virtual {p1, v0, v1, p2}, Lru/rustore/sdk/pay/internal/tn;->a(Lru/rustore/sdk/pay/internal/qb$f;ZZ)V

    .line 93
    .line 94
    .line 95
    return-void

    .line 96
    :cond_4
    instance-of v1, p1, Lru/rustore/sdk/pay/internal/f9;

    .line 97
    .line 98
    if-eqz v1, :cond_5

    .line 99
    .line 100
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/qb$b;

    .line 101
    .line 102
    if-eqz v1, :cond_5

    .line 103
    .line 104
    check-cast p1, Lru/rustore/sdk/pay/internal/f9;

    .line 105
    .line 106
    check-cast v0, Lru/rustore/sdk/pay/internal/qb$b;

    .line 107
    .line 108
    iget-boolean p2, p2, Lru/rustore/sdk/pay/internal/ct;->b:Z

    .line 109
    .line 110
    invoke-virtual {p1, v0, p2}, Lru/rustore/sdk/pay/internal/f9;->a(Lru/rustore/sdk/pay/internal/qb$b;Z)V

    .line 111
    .line 112
    .line 113
    return-void

    .line 114
    :cond_5
    instance-of v1, p1, Lru/rustore/sdk/pay/internal/xn;

    .line 115
    .line 116
    if-eqz v1, :cond_6

    .line 117
    .line 118
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/qb$h;

    .line 119
    .line 120
    if-eqz v1, :cond_6

    .line 121
    .line 122
    check-cast p1, Lru/rustore/sdk/pay/internal/xn;

    .line 123
    .line 124
    check-cast v0, Lru/rustore/sdk/pay/internal/qb$h;

    .line 125
    .line 126
    iget-boolean p2, p2, Lru/rustore/sdk/pay/internal/ct;->b:Z

    .line 127
    .line 128
    invoke-virtual {p1, v0, p2}, Lru/rustore/sdk/pay/internal/xn;->a(Lru/rustore/sdk/pay/internal/qb$h;Z)V

    .line 129
    .line 130
    .line 131
    return-void

    .line 132
    :cond_6
    instance-of v1, p1, Lru/rustore/sdk/pay/internal/s6;

    .line 133
    .line 134
    if-eqz v1, :cond_7

    .line 135
    .line 136
    instance-of v1, v0, Lru/rustore/sdk/pay/internal/qb$a;

    .line 137
    .line 138
    if-eqz v1, :cond_7

    .line 139
    .line 140
    check-cast p1, Lru/rustore/sdk/pay/internal/s6;

    .line 141
    .line 142
    check-cast v0, Lru/rustore/sdk/pay/internal/qb$a;

    .line 143
    .line 144
    iget-boolean p2, p2, Lru/rustore/sdk/pay/internal/ct;->b:Z

    .line 145
    .line 146
    invoke-virtual {p1, v0, p2}, Lru/rustore/sdk/pay/internal/s6;->a(Lru/rustore/sdk/pay/internal/qb$a;Z)V

    .line 147
    .line 148
    .line 149
    return-void

    .line 150
    :cond_7
    instance-of p2, p1, Lru/rustore/sdk/pay/internal/ee;

    .line 151
    .line 152
    if-eqz p2, :cond_8

    .line 153
    .line 154
    instance-of p2, v0, Lru/rustore/sdk/pay/internal/qb$d;

    .line 155
    .line 156
    if-eqz p2, :cond_8

    .line 157
    .line 158
    check-cast p1, Lru/rustore/sdk/pay/internal/ee;

    .line 159
    .line 160
    check-cast v0, Lru/rustore/sdk/pay/internal/qb$d;

    .line 161
    .line 162
    invoke-virtual {p1, v0}, Lru/rustore/sdk/pay/internal/ee;->a(Lru/rustore/sdk/pay/internal/qb$d;)V

    .line 163
    .line 164
    .line 165
    :cond_8
    return-void
.end method

.method public final onCreateViewHolder(Landroid/view/ViewGroup;I)Lׅ/gb1;
    .locals 1

    .line 1
    const-string v0, "viewGroup"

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
    new-instance p2, Lru/rustore/sdk/pay/internal/ee;

    .line 18
    .line 19
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/wb;->a:Lkotlin/jvm/internal/FunctionReferenceImpl;

    .line 20
    .line 21
    invoke-direct {p2, p1, v0}, Lru/rustore/sdk/pay/internal/ee;-><init>(Landroid/view/ViewGroup;Lkotlin/jvm/functions/Function1;)V

    .line 22
    .line 23
    .line 24
    return-object p2

    .line 25
    :pswitch_1
    new-instance p2, Lru/rustore/sdk/pay/internal/s6;

    .line 26
    .line 27
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/wb;->a:Lkotlin/jvm/internal/FunctionReferenceImpl;

    .line 28
    .line 29
    invoke-direct {p2, p1, v0}, Lru/rustore/sdk/pay/internal/s6;-><init>(Landroid/view/ViewGroup;Lkotlin/jvm/functions/Function1;)V

    .line 30
    .line 31
    .line 32
    return-object p2

    .line 33
    :pswitch_2
    new-instance p2, Lru/rustore/sdk/pay/internal/xn;

    .line 34
    .line 35
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/wb;->a:Lkotlin/jvm/internal/FunctionReferenceImpl;

    .line 36
    .line 37
    invoke-direct {p2, p1, v0}, Lru/rustore/sdk/pay/internal/xn;-><init>(Landroid/view/ViewGroup;Lkotlin/jvm/functions/Function1;)V

    .line 38
    .line 39
    .line 40
    return-object p2

    .line 41
    :pswitch_3
    new-instance p2, Lru/rustore/sdk/pay/internal/f9;

    .line 42
    .line 43
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/wb;->a:Lkotlin/jvm/internal/FunctionReferenceImpl;

    .line 44
    .line 45
    invoke-direct {p2, p1, v0}, Lru/rustore/sdk/pay/internal/f9;-><init>(Landroid/view/ViewGroup;Lkotlin/jvm/functions/Function1;)V

    .line 46
    .line 47
    .line 48
    return-object p2

    .line 49
    :pswitch_4
    new-instance p2, Lru/rustore/sdk/pay/internal/tn;

    .line 50
    .line 51
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/wb;->a:Lkotlin/jvm/internal/FunctionReferenceImpl;

    .line 52
    .line 53
    invoke-direct {p2, p1, v0}, Lru/rustore/sdk/pay/internal/tn;-><init>(Landroid/view/ViewGroup;Lkotlin/jvm/functions/Function1;)V

    .line 54
    .line 55
    .line 56
    return-object p2

    .line 57
    :pswitch_5
    new-instance p2, Lru/rustore/sdk/pay/internal/rn;

    .line 58
    .line 59
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/wb;->a:Lkotlin/jvm/internal/FunctionReferenceImpl;

    .line 60
    .line 61
    invoke-direct {p2, p1, v0}, Lru/rustore/sdk/pay/internal/rn;-><init>(Landroid/view/ViewGroup;Lkotlin/jvm/functions/Function1;)V

    .line 62
    .line 63
    .line 64
    return-object p2

    .line 65
    :pswitch_6
    new-instance p2, Lru/rustore/sdk/pay/internal/zn;

    .line 66
    .line 67
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/wb;->a:Lkotlin/jvm/internal/FunctionReferenceImpl;

    .line 68
    .line 69
    invoke-direct {p2, p1, v0}, Lru/rustore/sdk/pay/internal/zn;-><init>(Landroid/view/ViewGroup;Lkotlin/jvm/functions/Function1;)V

    .line 70
    .line 71
    .line 72
    return-object p2

    .line 73
    :pswitch_7
    new-instance p2, Lru/rustore/sdk/pay/internal/p9;

    .line 74
    .line 75
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/wb;->a:Lkotlin/jvm/internal/FunctionReferenceImpl;

    .line 76
    .line 77
    invoke-direct {p2, p1, v0}, Lru/rustore/sdk/pay/internal/p9;-><init>(Landroid/view/ViewGroup;Lkotlin/jvm/functions/Function1;)V

    .line 78
    .line 79
    .line 80
    return-object p2

    .line 81
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
