.class public final synthetic Lcom/apple/android/music/player/s;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/player/s;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/player/s;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/player/s;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x3

    .line 4
    iget-object v3, p0, Lcom/apple/android/music/player/s;->c:Ljava/lang/Object;

    .line 5
    .line 6
    iget-object v4, p0, Lcom/apple/android/music/player/s;->b:Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v5, 0x1

    .line 9
    iget p0, p0, Lcom/apple/android/music/player/s;->a:I

    .line 10
    .line 11
    packed-switch p0, :pswitch_data_0

    .line 12
    .line 13
    .line 14
    check-cast p1, LU/E;

    .line 15
    .line 16
    const-string p0, "$this$LazyColumn"

    .line 17
    .line 18
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    sget-object p0, Lmc/p;->a:LH0/h;

    .line 22
    .line 23
    invoke-static {p1, v1, p0, v2}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 24
    .line 25
    .line 26
    new-instance p0, Lcom/apple/android/music/library/fragments/M;

    .line 27
    .line 28
    invoke-direct {p0, v5}, Lcom/apple/android/music/library/fragments/M;-><init>(I)V

    .line 29
    .line 30
    .line 31
    check-cast v4, Ljava/util/List;

    .line 32
    .line 33
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    new-instance v1, Lmc/J$b;

    .line 38
    .line 39
    invoke-direct {v1, p0, v4}, Lmc/J$b;-><init>(Lcom/apple/android/music/library/fragments/M;Ljava/util/List;)V

    .line 40
    .line 41
    .line 42
    new-instance p0, Lmc/J$c;

    .line 43
    .line 44
    invoke-direct {p0, v4}, Lmc/J$c;-><init>(Ljava/util/List;)V

    .line 45
    .line 46
    .line 47
    new-instance v2, Lmc/J$d;

    .line 48
    .line 49
    check-cast v3, Lmc/J;

    .line 50
    .line 51
    invoke-direct {v2, v4, v4, v3}, Lmc/J$d;-><init>(Ljava/util/List;Ljava/util/List;Lmc/J;)V

    .line 52
    .line 53
    .line 54
    new-instance v3, LH0/h;

    .line 55
    .line 56
    const v4, 0x799532c4

    .line 57
    .line 58
    .line 59
    invoke-direct {v3, v4, v2, v5}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 60
    .line 61
    .line 62
    invoke-interface {p1, v0, v1, p0, v3}, LU/E;->b(ILoi/l;Loi/l;LH0/h;)V

    .line 63
    .line 64
    .line 65
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 66
    .line 67
    return-object p0

    .line 68
    :pswitch_0
    check-cast p1, Lkotlin/Pair;

    .line 69
    .line 70
    sget p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;->h:I

    .line 71
    .line 72
    invoke-virtual {p1}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    check-cast p0, Ljava/lang/Number;

    .line 77
    .line 78
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 79
    .line 80
    .line 81
    move-result p0

    .line 82
    invoke-virtual {p1}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    check-cast p1, Landroid/os/Bundle;

    .line 87
    .line 88
    check-cast v4, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;

    .line 89
    .line 90
    iget-object v6, v4, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;->b:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 91
    .line 92
    check-cast v3, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 93
    .line 94
    if-ne v3, v6, :cond_6

    .line 95
    .line 96
    const/4 v6, 0x2

    .line 97
    if-eq p0, v6, :cond_5

    .line 98
    .line 99
    if-eq p0, v2, :cond_2

    .line 100
    .line 101
    packed-switch p0, :pswitch_data_1

    .line 102
    .line 103
    .line 104
    goto/16 :goto_0

    .line 105
    .line 106
    :pswitch_1
    invoke-virtual {v4}, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;->s1()Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    invoke-virtual {p0, v0}, Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;->setLoading(Z)V

    .line 111
    .line 112
    .line 113
    if-nez p1, :cond_0

    .line 114
    .line 115
    goto :goto_0

    .line 116
    :cond_0
    new-instance p0, Lcom/apple/android/music/ui/modal/a;

    .line 117
    .line 118
    const-string v0, "dialog_title"

    .line 119
    .line 120
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    if-nez v0, :cond_1

    .line 125
    .line 126
    const v0, 0x7f1405db

    .line 127
    .line 128
    .line 129
    invoke-virtual {v4, v0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    const-string v1, "getString(...)"

    .line 134
    .line 135
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    :cond_1
    const-string v1, "dialog_message"

    .line 139
    .line 140
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    new-instance v1, LF7/l;

    .line 145
    .line 146
    const/16 v2, 0x8

    .line 147
    .line 148
    invoke-direct {v1, v4, v2}, LF7/l;-><init>(Ljava/lang/Object;I)V

    .line 149
    .line 150
    .line 151
    invoke-direct {p0, v0, p1, v1}, Lcom/apple/android/music/ui/modal/a;-><init>(Ljava/lang/String;Ljava/lang/String;Loi/a;)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {v4, p0}, LYb/f;->showAlertDialog(Lcom/apple/android/music/ui/modal/a;)V

    .line 155
    .line 156
    .line 157
    goto :goto_0

    .line 158
    :pswitch_2
    invoke-virtual {v4}, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;->s1()Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;

    .line 159
    .line 160
    .line 161
    move-result-object p0

    .line 162
    invoke-virtual {p0, v0}, Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;->setLoading(Z)V

    .line 163
    .line 164
    .line 165
    goto :goto_0

    .line 166
    :pswitch_3
    invoke-virtual {v4}, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;->s1()Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;

    .line 167
    .line 168
    .line 169
    move-result-object p0

    .line 170
    invoke-virtual {p0, v5}, Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;->setLoading(Z)V

    .line 171
    .line 172
    .line 173
    goto :goto_0

    .line 174
    :cond_2
    invoke-virtual {v4}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 175
    .line 176
    .line 177
    move-result-object p0

    .line 178
    instance-of p1, p0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 179
    .line 180
    if-eqz p1, :cond_3

    .line 181
    .line 182
    move-object v1, p0

    .line 183
    check-cast v1, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 184
    .line 185
    :cond_3
    move-object v2, v1

    .line 186
    if-nez v2, :cond_4

    .line 187
    .line 188
    goto :goto_0

    .line 189
    :cond_4
    new-instance p0, Lcom/apple/android/music/utils/J0;

    .line 190
    .line 191
    invoke-direct {p0}, Lcom/apple/android/music/utils/J0;-><init>()V

    .line 192
    .line 193
    .line 194
    const/4 v5, 0x0

    .line 195
    const/4 v6, 0x0

    .line 196
    const-string v3, "student"

    .line 197
    .line 198
    const-string v4, "offers"

    .line 199
    .line 200
    const/4 v7, 0x0

    .line 201
    invoke-static/range {v2 .. v7}, Lcom/apple/android/music/utils/J0;->e(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)Landroid/content/Intent;

    .line 202
    .line 203
    .line 204
    move-result-object p0

    .line 205
    const/16 p1, 0x3e9

    .line 206
    .line 207
    invoke-virtual {v2, p0, p1}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->s0(Landroid/content/Intent;I)V

    .line 208
    .line 209
    .line 210
    goto :goto_0

    .line 211
    :cond_5
    invoke-virtual {v3}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->loadSubscriptionData()V

    .line 212
    .line 213
    .line 214
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 215
    .line 216
    goto :goto_1

    .line 217
    :cond_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 218
    .line 219
    :goto_1
    return-object p0

    .line 220
    :pswitch_4
    check-cast p1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;

    .line 221
    .line 222
    if-eqz p1, :cond_7

    .line 223
    .line 224
    iget-boolean p0, p1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->h:Z

    .line 225
    .line 226
    if-nez p0, :cond_7

    .line 227
    .line 228
    check-cast v3, Lcom/apple/android/music/player/A$a;

    .line 229
    .line 230
    invoke-virtual {v3}, Landroidx/recyclerview/widget/RecyclerView$D;->c()I

    .line 231
    .line 232
    .line 233
    move-result p0

    .line 234
    check-cast v4, Lcom/apple/android/music/player/A;

    .line 235
    .line 236
    invoke-virtual {v4, p0, v5}, Lcom/apple/android/music/player/A;->F(IZ)I

    .line 237
    .line 238
    .line 239
    move-result p0

    .line 240
    iget p1, p1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->a:I

    .line 241
    .line 242
    if-ne p1, p0, :cond_7

    .line 243
    .line 244
    move v0, v5

    .line 245
    :cond_7
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 246
    .line 247
    .line 248
    move-result-object p0

    .line 249
    return-object p0

    .line 250
    nop

    .line 251
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_0
    .end packed-switch

    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    :pswitch_data_1
    .packed-switch 0x67
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method
