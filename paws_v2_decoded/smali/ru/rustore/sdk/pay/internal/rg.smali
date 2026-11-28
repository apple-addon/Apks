.class public final Lru/rustore/sdk/pay/internal/rg;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/lg;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/lg;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/rg;->a:Lru/rustore/sdk/pay/internal/lg;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Lru/rustore/sdk/pay/internal/b6;

    .line 2
    .line 3
    const-string v0, "error"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/x5;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/rg;->a:Lru/rustore/sdk/pay/internal/lg;

    .line 13
    .line 14
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/lg;->g0:Landroid/view/View;

    .line 15
    .line 16
    if-eqz v0, :cond_7

    .line 17
    .line 18
    sget v1, Lru/rustore/sdk/pay/R$string;->sdk_pay_coupon_selection_error:I

    .line 19
    .line 20
    invoke-virtual {p1, v1}, Landroidx/fragment/app/B;->getString(I)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-static {v0, p1}, Lru/rustore/sdk/pay/internal/yt;->a(Landroid/view/View;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    goto/16 :goto_0

    .line 28
    .line 29
    :cond_0
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/z5;

    .line 30
    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/rg;->a:Lru/rustore/sdk/pay/internal/lg;

    .line 34
    .line 35
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/lg;->g0:Landroid/view/View;

    .line 36
    .line 37
    if-eqz v0, :cond_7

    .line 38
    .line 39
    sget v1, Lru/rustore/sdk/pay/R$string;->sdk_pay_coupon_unselect_error:I

    .line 40
    .line 41
    invoke-virtual {p1, v1}, Landroidx/fragment/app/B;->getString(I)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-static {v0, p1}, Lru/rustore/sdk/pay/internal/yt;->a(Landroid/view/View;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    goto/16 :goto_0

    .line 49
    .line 50
    :cond_1
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/y5;

    .line 51
    .line 52
    if-eqz v0, :cond_2

    .line 53
    .line 54
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/rg;->a:Lru/rustore/sdk/pay/internal/lg;

    .line 55
    .line 56
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/lg;->g0:Landroid/view/View;

    .line 57
    .line 58
    if-eqz v0, :cond_7

    .line 59
    .line 60
    sget v1, Lru/rustore/sdk/pay/R$string;->sdk_pay_coupon_select_locked_message:I

    .line 61
    .line 62
    invoke-virtual {p1, v1}, Landroidx/fragment/app/B;->getString(I)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    invoke-static {v0, p1}, Lru/rustore/sdk/pay/internal/yt;->a(Landroid/view/View;Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_2
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/a6;

    .line 71
    .line 72
    if-eqz v0, :cond_3

    .line 73
    .line 74
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/rg;->a:Lru/rustore/sdk/pay/internal/lg;

    .line 75
    .line 76
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/lg;->g0:Landroid/view/View;

    .line 77
    .line 78
    if-eqz v0, :cond_7

    .line 79
    .line 80
    sget v1, Lru/rustore/sdk/pay/R$string;->sdk_pay_coupon_unselect_locked_message:I

    .line 81
    .line 82
    invoke-virtual {p1, v1}, Landroidx/fragment/app/B;->getString(I)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    invoke-static {v0, p1}, Lru/rustore/sdk/pay/internal/yt;->a(Landroid/view/View;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_3
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/t5;

    .line 91
    .line 92
    if-eqz v0, :cond_4

    .line 93
    .line 94
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/rg;->a:Lru/rustore/sdk/pay/internal/lg;

    .line 95
    .line 96
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/lg;->g0:Landroid/view/View;

    .line 97
    .line 98
    if-eqz v0, :cond_7

    .line 99
    .line 100
    sget v1, Lru/rustore/sdk/pay/R$string;->sdk_pay_bonuses_selection_error:I

    .line 101
    .line 102
    invoke-virtual {p1, v1}, Landroidx/fragment/app/B;->getString(I)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    invoke-static {v0, p1}, Lru/rustore/sdk/pay/internal/yt;->a(Landroid/view/View;Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    goto :goto_0

    .line 110
    :cond_4
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/v5;

    .line 111
    .line 112
    if-eqz v0, :cond_5

    .line 113
    .line 114
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/rg;->a:Lru/rustore/sdk/pay/internal/lg;

    .line 115
    .line 116
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/lg;->g0:Landroid/view/View;

    .line 117
    .line 118
    if-eqz v0, :cond_7

    .line 119
    .line 120
    sget v1, Lru/rustore/sdk/pay/R$string;->sdk_pay_bonuses_unselect_error:I

    .line 121
    .line 122
    invoke-virtual {p1, v1}, Landroidx/fragment/app/B;->getString(I)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    invoke-static {v0, p1}, Lru/rustore/sdk/pay/internal/yt;->a(Landroid/view/View;Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    goto :goto_0

    .line 130
    :cond_5
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/u5;

    .line 131
    .line 132
    if-eqz v0, :cond_6

    .line 133
    .line 134
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/rg;->a:Lru/rustore/sdk/pay/internal/lg;

    .line 135
    .line 136
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/lg;->g0:Landroid/view/View;

    .line 137
    .line 138
    if-eqz v0, :cond_7

    .line 139
    .line 140
    sget v1, Lru/rustore/sdk/pay/R$string;->sdk_pay_bonuses_select_locked_message:I

    .line 141
    .line 142
    invoke-virtual {p1, v1}, Landroidx/fragment/app/B;->getString(I)Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    invoke-static {v0, p1}, Lru/rustore/sdk/pay/internal/yt;->a(Landroid/view/View;Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    goto :goto_0

    .line 150
    :cond_6
    instance-of p1, p1, Lru/rustore/sdk/pay/internal/w5;

    .line 151
    .line 152
    if-eqz p1, :cond_7

    .line 153
    .line 154
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/rg;->a:Lru/rustore/sdk/pay/internal/lg;

    .line 155
    .line 156
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/lg;->g0:Landroid/view/View;

    .line 157
    .line 158
    if-eqz v0, :cond_7

    .line 159
    .line 160
    sget v1, Lru/rustore/sdk/pay/R$string;->sdk_pay_bonuses_unselect_locked_message:I

    .line 161
    .line 162
    invoke-virtual {p1, v1}, Landroidx/fragment/app/B;->getString(I)Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object p1

    .line 166
    invoke-static {v0, p1}, Lru/rustore/sdk/pay/internal/yt;->a(Landroid/view/View;Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    :cond_7
    :goto_0
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 170
    .line 171
    return-object p1
.end method
