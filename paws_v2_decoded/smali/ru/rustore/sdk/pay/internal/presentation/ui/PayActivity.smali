.class public final Lru/rustore/sdk/pay/internal/presentation/ui/PayActivity;
.super Lׅ/f60;
.source "_"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lru/rustore/sdk/pay/internal/presentation/ui/PayActivity$a;
    }
.end annotation


# static fields
.field public static final synthetic a:I


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lׅ/f60;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final onCreate(Landroid/os/Bundle;)V
    .locals 6

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const-string v1, "SDK_THEME_TAG"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/16 v3, 0x21

    .line 7
    .line 8
    if-lt v0, v3, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 11
    .line 12
    .line 13
    move-result-object v4

    .line 14
    invoke-virtual {v4}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 15
    .line 16
    .line 17
    move-result-object v4

    .line 18
    if-eqz v4, :cond_2

    .line 19
    .line 20
    const-class v5, Lru/rustore/sdk/pay/model/SdkTheme;

    .line 21
    .line 22
    invoke-virtual {v4, v1, v5}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;Ljava/lang/Class;)Ljava/io/Serializable;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    check-cast v1, Lru/rustore/sdk/pay/model/SdkTheme;

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_0
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    invoke-virtual {v4}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    if-eqz v4, :cond_1

    .line 38
    .line 39
    invoke-virtual {v4, v1}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    goto :goto_0

    .line 44
    :cond_1
    move-object v1, v2

    .line 45
    :goto_0
    instance-of v4, v1, Lru/rustore/sdk/pay/model/SdkTheme;

    .line 46
    .line 47
    if-eqz v4, :cond_2

    .line 48
    .line 49
    check-cast v1, Lru/rustore/sdk/pay/model/SdkTheme;

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_2
    move-object v1, v2

    .line 53
    :goto_1
    const/4 v4, -0x1

    .line 54
    if-nez v1, :cond_3

    .line 55
    .line 56
    const/4 v1, -0x1

    .line 57
    goto :goto_2

    .line 58
    :cond_3
    sget-object v5, Lru/rustore/sdk/pay/internal/presentation/ui/PayActivity$a;->a:[I

    .line 59
    .line 60
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    aget v1, v5, v1

    .line 65
    .line 66
    :goto_2
    const/4 v5, 0x2

    .line 67
    if-eq v1, v4, :cond_6

    .line 68
    .line 69
    const/4 v4, 0x1

    .line 70
    if-eq v1, v4, :cond_5

    .line 71
    .line 72
    if-eq v1, v5, :cond_4

    .line 73
    .line 74
    goto :goto_3

    .line 75
    :cond_4
    sget v1, Lru/rustore/sdk/pay/R$style;->SdkPayTheme_Dark:I

    .line 76
    .line 77
    invoke-virtual {p0, v1}, Landroid/content/Context;->setTheme(I)V

    .line 78
    .line 79
    .line 80
    goto :goto_3

    .line 81
    :cond_5
    sget v1, Lru/rustore/sdk/pay/R$style;->SdkPayTheme_Light:I

    .line 82
    .line 83
    invoke-virtual {p0, v1}, Landroid/content/Context;->setTheme(I)V

    .line 84
    .line 85
    .line 86
    goto :goto_3

    .line 87
    :cond_6
    sget v1, Lru/rustore/sdk/pay/R$style;->SdkPayTheme_Light:I

    .line 88
    .line 89
    invoke-virtual {p0, v1}, Landroid/content/Context;->setTheme(I)V

    .line 90
    .line 91
    .line 92
    :goto_3
    invoke-super {p0, p1}, Lׅ/f60;->onCreate(Landroid/os/Bundle;)V

    .line 93
    .line 94
    .line 95
    if-eqz p1, :cond_8

    .line 96
    .line 97
    sget-object p1, Lru/rustore/sdk/pay/internal/cp;->A4:Lru/rustore/sdk/pay/internal/cp;

    .line 98
    .line 99
    if-eqz p1, :cond_7

    .line 100
    .line 101
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/hp;->u2:Lkotlin/Lazy;

    .line 102
    .line 103
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    check-cast p1, Lru/rustore/sdk/pay/internal/h7;

    .line 108
    .line 109
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/h7;->a:Lru/rustore/sdk/pay/internal/l;

    .line 110
    .line 111
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/l;->a:Lru/rustore/sdk/pay/internal/k;

    .line 112
    .line 113
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/k;->a:Lru/rustore/sdk/pay/internal/j;

    .line 114
    .line 115
    if-nez p1, :cond_8

    .line 116
    .line 117
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 118
    .line 119
    .line 120
    return-void

    .line 121
    :cond_7
    new-instance p1, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayClientNotCreated;

    .line 122
    .line 123
    const-string v0, "To get an instance of the RuStorePayClient, you must first initialize it"

    .line 124
    .line 125
    invoke-direct {p1, v0, v2, v5, v2}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePayClientNotCreated;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 126
    .line 127
    .line 128
    throw p1

    .line 129
    :cond_8
    invoke-virtual {p0}, Lׅ/f60;->getSupportFragmentManager()Landroidx/fragment/app/A;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    const-string v1, "INITIAL_DIALOG_TAG"

    .line 134
    .line 135
    invoke-virtual {p1, v1}, Landroidx/fragment/app/A;->e(Ljava/lang/String;)Landroidx/fragment/app/B;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    if-nez p1, :cond_d

    .line 140
    .line 141
    const-string p1, "PAYMENT_TYPE_TAG"

    .line 142
    .line 143
    if-lt v0, v3, :cond_9

    .line 144
    .line 145
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    invoke-virtual {v0}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    if-eqz v0, :cond_b

    .line 154
    .line 155
    const-class v3, Lru/rustore/sdk/pay/internal/vc;

    .line 156
    .line 157
    invoke-virtual {v0, p1, v3}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;Ljava/lang/Class;)Ljava/io/Serializable;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    check-cast v0, Lru/rustore/sdk/pay/internal/vc;

    .line 162
    .line 163
    goto :goto_5

    .line 164
    :cond_9
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    invoke-virtual {v0}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    if-eqz v0, :cond_a

    .line 173
    .line 174
    invoke-virtual {v0, p1}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 175
    .line 176
    .line 177
    move-result-object v0

    .line 178
    goto :goto_4

    .line 179
    :cond_a
    move-object v0, v2

    .line 180
    :goto_4
    instance-of v3, v0, Lru/rustore/sdk/pay/internal/vc;

    .line 181
    .line 182
    if-eqz v3, :cond_b

    .line 183
    .line 184
    check-cast v0, Lru/rustore/sdk/pay/internal/vc;

    .line 185
    .line 186
    goto :goto_5

    .line 187
    :cond_b
    move-object v0, v2

    .line 188
    :goto_5
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 189
    .line 190
    .line 191
    move-result-object v3

    .line 192
    invoke-virtual {v3}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 193
    .line 194
    .line 195
    move-result-object v3

    .line 196
    const-string v4, "START_DESTINATION_TAG"

    .line 197
    .line 198
    if-eqz v3, :cond_c

    .line 199
    .line 200
    invoke-virtual {v3, v4}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v2

    .line 204
    :cond_c
    new-instance v3, Lru/rustore/sdk/pay/internal/g8;

    .line 205
    .line 206
    invoke-direct {v3}, Lru/rustore/sdk/pay/internal/g8;-><init>()V

    .line 207
    .line 208
    .line 209
    new-instance v5, Landroid/os/Bundle;

    .line 210
    .line 211
    invoke-direct {v5}, Landroid/os/Bundle;-><init>()V

    .line 212
    .line 213
    .line 214
    invoke-virtual {v5, p1, v0}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 215
    .line 216
    .line 217
    invoke-virtual {v5, v4, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 218
    .line 219
    .line 220
    invoke-virtual {v3, v5}, Landroidx/fragment/app/B;->setArguments(Landroid/os/Bundle;)V

    .line 221
    .line 222
    .line 223
    invoke-virtual {p0}, Lׅ/f60;->getSupportFragmentManager()Landroidx/fragment/app/A;

    .line 224
    .line 225
    .line 226
    move-result-object p1

    .line 227
    invoke-virtual {v3, p1, v1}, Lׅ/mt;->show(Landroidx/fragment/app/A;Ljava/lang/String;)V

    .line 228
    .line 229
    .line 230
    :cond_d
    return-void
.end method
