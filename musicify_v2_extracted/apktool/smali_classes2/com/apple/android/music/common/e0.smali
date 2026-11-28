.class public final synthetic Lcom/apple/android/music/common/e0;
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
    iput p2, p0, Lcom/apple/android/music/common/e0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/common/e0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/common/e0;->c:Ljava/lang/Object;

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
    .locals 3

    .line 1
    iget v0, p0, Lcom/apple/android/music/common/e0;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, LGj/j;

    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/common/e0;->b:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Lkotlin/jvm/internal/D;

    .line 11
    .line 12
    iget v1, v0, Lkotlin/jvm/internal/D;->a:I

    .line 13
    .line 14
    const/4 v2, -0x1

    .line 15
    if-ne v1, v2, :cond_0

    .line 16
    .line 17
    invoke-interface {p1}, LGj/j;->a()Lui/f;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    iget v1, v1, Lui/d;->a:I

    .line 22
    .line 23
    iput v1, v0, Lkotlin/jvm/internal/D;->a:I

    .line 24
    .line 25
    :cond_0
    invoke-interface {p1}, LGj/j;->a()Lui/f;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    iget p1, p1, Lui/d;->b:I

    .line 30
    .line 31
    add-int/lit8 p1, p1, 0x1

    .line 32
    .line 33
    iget-object p0, p0, Lcom/apple/android/music/common/e0;->c:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast p0, Lkotlin/jvm/internal/D;

    .line 36
    .line 37
    iput p1, p0, Lkotlin/jvm/internal/D;->a:I

    .line 38
    .line 39
    const-string p0, ""

    .line 40
    .line 41
    return-object p0

    .line 42
    :pswitch_0
    check-cast p1, Ljava/lang/Boolean;

    .line 43
    .line 44
    iget-object v0, p0, Lcom/apple/android/music/common/e0;->b:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v0, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;

    .line 47
    .line 48
    iget-object v1, v0, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;->b:Ljava/lang/String;

    .line 49
    .line 50
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 51
    .line 52
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    if-eqz p1, :cond_1

    .line 57
    .line 58
    iget-object p1, v0, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;->g:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 59
    .line 60
    if-eqz p1, :cond_1

    .line 61
    .line 62
    invoke-virtual {v0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    const-string v1, "requireActivity(...)"

    .line 67
    .line 68
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    iget-object p0, p0, Lcom/apple/android/music/common/e0;->c:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast p0, Ljava/lang/String;

    .line 74
    .line 75
    invoke-virtual {p1, v0, p0}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->onOfferClicked(Landroid/app/Activity;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 79
    .line 80
    return-object p0

    .line 81
    :pswitch_1
    iget-object v0, p0, Lcom/apple/android/music/common/e0;->c:Ljava/lang/Object;

    .line 82
    .line 83
    check-cast v0, Landroidx/lifecycle/C;

    .line 84
    .line 85
    check-cast p1, Ljava/lang/String;

    .line 86
    .line 87
    iget-object p0, p0, Lcom/apple/android/music/common/e0;->b:Ljava/lang/Object;

    .line 88
    .line 89
    check-cast p0, Lcom/apple/android/music/radio2/RadioViewModel;

    .line 90
    .line 91
    invoke-static {p0, v0, p1}, Lcom/apple/android/music/radio2/RadioViewModel;->i(Lcom/apple/android/music/radio2/RadioViewModel;Landroidx/lifecycle/C;Ljava/lang/String;)Lkotlin/Unit;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    return-object p0

    .line 96
    :pswitch_2
    check-cast p1, Lo5/a;

    .line 97
    .line 98
    iget-object v0, p0, Lcom/apple/android/music/common/e0;->b:Ljava/lang/Object;

    .line 99
    .line 100
    check-cast v0, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;

    .line 101
    .line 102
    iget-object p0, p0, Lcom/apple/android/music/common/e0;->c:Ljava/lang/Object;

    .line 103
    .line 104
    check-cast p0, Lcom/apple/android/music/data/emoji/db/entities/Emoji;

    .line 105
    .line 106
    invoke-static {v0, p0, p1}, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;->i(Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;Lcom/apple/android/music/data/emoji/db/entities/Emoji;Lo5/a;)J

    .line 107
    .line 108
    .line 109
    move-result-wide p0

    .line 110
    invoke-static {p0, p1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    return-object p0

    .line 115
    :pswitch_3
    check-cast p1, Ljava/util/List;

    .line 116
    .line 117
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 118
    .line 119
    .line 120
    check-cast p1, Ljava/lang/Iterable;

    .line 121
    .line 122
    instance-of v0, p1, Ljava/util/Collection;

    .line 123
    .line 124
    if-eqz v0, :cond_2

    .line 125
    .line 126
    move-object v0, p1

    .line 127
    check-cast v0, Ljava/util/Collection;

    .line 128
    .line 129
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 130
    .line 131
    .line 132
    move-result v0

    .line 133
    if-eqz v0, :cond_2

    .line 134
    .line 135
    goto :goto_0

    .line 136
    :cond_2
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    :cond_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 141
    .line 142
    .line 143
    move-result v0

    .line 144
    if-eqz v0, :cond_4

    .line 145
    .line 146
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    check-cast v0, Lcom/apple/android/music/common/y;

    .line 151
    .line 152
    sget-object v1, Lcom/apple/android/music/common/z;->NEW:Lcom/apple/android/music/common/z;

    .line 153
    .line 154
    iget-object v0, v0, Lcom/apple/android/music/common/y;->a:Lcom/apple/android/music/common/z;

    .line 155
    .line 156
    if-ne v1, v0, :cond_3

    .line 157
    .line 158
    goto :goto_2

    .line 159
    :cond_4
    :goto_0
    iget-object p1, p0, Lcom/apple/android/music/common/e0;->b:Ljava/lang/Object;

    .line 160
    .line 161
    check-cast p1, Lcom/google/android/material/bottomnavigation/BottomNavigationView;

    .line 162
    .line 163
    const v0, 0x7f0a0061

    .line 164
    .line 165
    .line 166
    if-eqz p1, :cond_5

    .line 167
    .line 168
    invoke-virtual {p1}, Luf/j;->getMenu()Landroid/view/Menu;

    .line 169
    .line 170
    .line 171
    move-result-object v1

    .line 172
    if-eqz v1, :cond_5

    .line 173
    .line 174
    invoke-interface {v1, v0}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    .line 175
    .line 176
    .line 177
    move-result-object v1

    .line 178
    goto :goto_1

    .line 179
    :cond_5
    const/4 v1, 0x0

    .line 180
    :goto_1
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    if-eqz v1, :cond_7

    .line 184
    .line 185
    if-eqz p1, :cond_6

    .line 186
    .line 187
    invoke-virtual {p1}, Luf/j;->getMenu()Landroid/view/Menu;

    .line 188
    .line 189
    .line 190
    move-result-object p1

    .line 191
    if-eqz p1, :cond_6

    .line 192
    .line 193
    invoke-interface {p1, v0}, Landroid/view/Menu;->removeItem(I)V

    .line 194
    .line 195
    .line 196
    :cond_6
    iget-object p0, p0, Lcom/apple/android/music/common/e0;->c:Ljava/lang/Object;

    .line 197
    .line 198
    check-cast p0, Lcom/apple/android/music/common/MainContentActivity;

    .line 199
    .line 200
    iget-object p0, p0, Lcom/apple/android/music/common/MainContentActivity;->r1:LM9/h;

    .line 201
    .line 202
    iget-object p0, p0, LM9/h;->a:Ljava/lang/String;

    .line 203
    .line 204
    sget-object p1, LM9/h;->e:Ljava/util/HashMap;

    .line 205
    .line 206
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 207
    .line 208
    .line 209
    move-result-object v0

    .line 210
    invoke-virtual {p1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 211
    .line 212
    .line 213
    move-result-object p1

    .line 214
    check-cast p1, Ljava/lang/String;

    .line 215
    .line 216
    invoke-static {p0, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 217
    .line 218
    .line 219
    :cond_7
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 220
    .line 221
    return-object p0

    .line 222
    nop

    .line 223
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
