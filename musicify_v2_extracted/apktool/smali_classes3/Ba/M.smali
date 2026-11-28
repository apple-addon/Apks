.class public final synthetic LBa/M;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LBa/M;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LBa/M;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 8

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    iget v2, p0, LBa/M;->a:I

    .line 4
    .line 5
    packed-switch v2, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, LBa/M;->b:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p0, Ll0/t;

    .line 11
    .line 12
    invoke-static {p0}, Lo1/k;->d(Lo1/j;)V

    .line 13
    .line 14
    .line 15
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    .line 17
    return-object p0

    .line 18
    :pswitch_0
    iget-object p0, p0, LBa/M;->b:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast p0, LU/L;

    .line 21
    .line 22
    iget-object p0, p0, LU/L;->i:LO/D;

    .line 23
    .line 24
    invoke-virtual {p0}, LO/D;->b()Z

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0

    .line 33
    :pswitch_1
    sget v0, Lcom/apple/android/music/social/fragments/SocialUpsellFragment;->c:I

    .line 34
    .line 35
    iget-object p0, p0, LBa/M;->b:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast p0, Lcom/apple/android/music/social/fragments/SocialUpsellFragment;

    .line 38
    .line 39
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    const-string v3, "subscriptionoffers"

    .line 44
    .line 45
    const-string v4, "offers"

    .line 46
    .line 47
    const/4 v5, 0x0

    .line 48
    const-string v6, "socialUpsell"

    .line 49
    .line 50
    const/4 v7, 0x0

    .line 51
    invoke-static/range {v2 .. v7}, Lcom/apple/android/music/utils/J0;->e(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)Landroid/content/Intent;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/common/BaseActivityFragment;->startActivityOrFragment(Landroid/content/Intent;I)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->finish()V

    .line 59
    .line 60
    .line 61
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 62
    .line 63
    return-object p0

    .line 64
    :pswitch_2
    iget-object p0, p0, LBa/M;->b:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast p0, Lcom/apple/android/music/settings2/fragment/SettingsFragment;

    .line 67
    .line 68
    sget v1, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->Y:I

    .line 69
    .line 70
    invoke-static {}, Lja/u0;->b()Z

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    if-nez v1, :cond_0

    .line 75
    .line 76
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    if-eqz v1, :cond_1

    .line 81
    .line 82
    iget-object p0, p0, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->T:Lcom/apple/android/music/settings2/fragment/E;

    .line 83
    .line 84
    sget v2, LOa/o;->a:I

    .line 85
    .line 86
    invoke-static {}, Lja/u0;->b()Z

    .line 87
    .line 88
    .line 89
    move-result v2

    .line 90
    if-nez v2, :cond_1

    .line 91
    .line 92
    const v2, 0x7f1404af

    .line 93
    .line 94
    .line 95
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    new-instance v3, Ljava/util/ArrayList;

    .line 100
    .line 101
    invoke-direct {v3, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 102
    .line 103
    .line 104
    new-instance v4, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 105
    .line 106
    const v5, 0x7f1400ee

    .line 107
    .line 108
    .line 109
    invoke-virtual {v1, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v5

    .line 113
    invoke-direct {v4, v5, p0}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 114
    .line 115
    .line 116
    invoke-static {v3, v4}, LI6/P;->d(Ljava/util/ArrayList;Lcom/apple/android/music/commerce/fragments/b$d;)Lcom/apple/android/music/commerce/fragments/b$c;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    iput-object v2, p0, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 121
    .line 122
    iput-object v3, p0, Lcom/apple/android/music/commerce/fragments/b$c;->c:Ljava/util/ArrayList;

    .line 123
    .line 124
    iput-boolean v0, p0, Lcom/apple/android/music/commerce/fragments/b$c;->d:Z

    .line 125
    .line 126
    invoke-static {p0}, Lcom/apple/android/music/commerce/fragments/b;->e1(Lcom/apple/android/music/commerce/fragments/b$c;)Lcom/apple/android/music/commerce/fragments/b;

    .line 127
    .line 128
    .line 129
    move-result-object p0

    .line 130
    invoke-virtual {v1}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    const-string v1, "b"

    .line 135
    .line 136
    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/commerce/fragments/b;->show(Landroidx/fragment/app/G;Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 140
    .line 141
    sput-object p0, Lja/u0;->w:Ljava/lang/Boolean;

    .line 142
    .line 143
    sget-object v0, Lja/u0;->a:Lja/u0;

    .line 144
    .line 145
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 146
    .line 147
    .line 148
    invoke-static {}, Lja/u0;->j()Lja/E0;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    sget-object v1, Lja/u0;->k:LO2/e$a;

    .line 153
    .line 154
    invoke-virtual {v0, v1, p0}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 155
    .line 156
    .line 157
    goto :goto_0

    .line 158
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->s1()V

    .line 159
    .line 160
    .line 161
    :cond_1
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 162
    .line 163
    return-object p0

    .line 164
    :pswitch_3
    iget-object p0, p0, LBa/M;->b:Ljava/lang/Object;

    .line 165
    .line 166
    check-cast p0, Lcom/google/android/exoplayer2/ExoPlayer;

    .line 167
    .line 168
    invoke-interface {p0}, Lcom/google/android/exoplayer2/ExoPlayer;->getCurrentPositionExact()J

    .line 169
    .line 170
    .line 171
    move-result-wide v0

    .line 172
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 173
    .line 174
    .line 175
    move-result-object p0

    .line 176
    return-object p0

    .line 177
    :pswitch_4
    sget v0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->k:I

    .line 178
    .line 179
    iget-object p0, p0, LBa/M;->b:Ljava/lang/Object;

    .line 180
    .line 181
    check-cast p0, Lcom/apple/android/music/mediaapi/models/Album;

    .line 182
    .line 183
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object p0

    .line 187
    const-string v0, "header title="

    .line 188
    .line 189
    invoke-static {v0, p0}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object p0

    .line 193
    return-object p0

    .line 194
    :pswitch_5
    iget-object p0, p0, LBa/M;->b:Ljava/lang/Object;

    .line 195
    .line 196
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;

    .line 197
    .line 198
    invoke-static {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->r1(Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;)Lic/a;

    .line 199
    .line 200
    .line 201
    move-result-object p0

    .line 202
    return-object p0

    .line 203
    :pswitch_6
    iget-object p0, p0, LBa/M;->b:Ljava/lang/Object;

    .line 204
    .line 205
    check-cast p0, Lm0/q;

    .line 206
    .line 207
    invoke-virtual {p0, v0, v1}, Lm0/q;->p(ZZ)Lm0/e;

    .line 208
    .line 209
    .line 210
    move-result-object p0

    .line 211
    return-object p0

    .line 212
    :pswitch_7
    iget-object p0, p0, LBa/M;->b:Ljava/lang/Object;

    .line 213
    .line 214
    check-cast p0, Loi/a;

    .line 215
    .line 216
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 220
    .line 221
    return-object p0

    .line 222
    :pswitch_8
    iget-object p0, p0, LBa/M;->b:Ljava/lang/Object;

    .line 223
    .line 224
    check-cast p0, LBa/C$d;

    .line 225
    .line 226
    iget-object p0, p0, LBa/C$d;->e:Loi/a;

    .line 227
    .line 228
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 232
    .line 233
    return-object p0

    .line 234
    nop

    .line 235
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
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
