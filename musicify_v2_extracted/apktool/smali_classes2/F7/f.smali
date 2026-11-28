.class public final synthetic LF7/f;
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
    iput p2, p0, LF7/f;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LF7/f;->b:Ljava/lang/Object;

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
    .locals 9

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, LF7/f;->b:Ljava/lang/Object;

    .line 3
    .line 4
    iget p0, p0, LF7/f;->a:I

    .line 5
    .line 6
    packed-switch p0, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    sget p0, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;->e:I

    .line 10
    .line 11
    check-cast v1, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;

    .line 12
    .line 13
    invoke-virtual {v1}, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;->t1()Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-virtual {p0}, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;->reload()V

    .line 18
    .line 19
    .line 20
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 21
    .line 22
    return-object p0

    .line 23
    :pswitch_0
    check-cast v1, Llb/b;

    .line 24
    .line 25
    iget-object p0, v1, Llb/b;->g:Lai/t;

    .line 26
    .line 27
    invoke-virtual {p0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    check-cast p0, Lcom/apple/android/music/storeapi/stores/interfaces/DeviceStoreInterface;

    .line 32
    .line 33
    return-object p0

    .line 34
    :pswitch_1
    check-cast v1, Ll0/b1;

    .line 35
    .line 36
    invoke-virtual {v1}, Ll0/b1;->w2()Z

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    if-nez p0, :cond_0

    .line 41
    .line 42
    iget-object p0, v1, Ll0/b1;->c0:LK/l0;

    .line 43
    .line 44
    iget-boolean v0, p0, LO0/i$c;->H:Z

    .line 45
    .line 46
    if-eqz v0, :cond_1

    .line 47
    .line 48
    const/4 v0, 0x7

    .line 49
    iget-object p0, p0, LK/l0;->X:LT0/I;

    .line 50
    .line 51
    invoke-interface {p0, v0}, LT0/I;->v(I)Z

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_0
    invoke-virtual {v1}, Ll0/b1;->x2()Lp1/a1;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    invoke-interface {p0}, Lp1/a1;->a()V

    .line 60
    .line 61
    .line 62
    :cond_1
    :goto_0
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 63
    .line 64
    return-object p0

    .line 65
    :pswitch_2
    check-cast v1, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;

    .line 66
    .line 67
    invoke-static {v1}, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;->a(Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    return-object p0

    .line 72
    :pswitch_3
    sget p0, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->g:I

    .line 73
    .line 74
    check-cast v1, Lcom/apple/android/music/social/fragments/SocialProfileFragment;

    .line 75
    .line 76
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 77
    .line 78
    iget-object v2, v1, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->c:Lz0/C0;

    .line 79
    .line 80
    invoke-virtual {v2, p0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v1}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 84
    .line 85
    .line 86
    move-result-object v3

    .line 87
    const-string v4, "subscriptionoffers"

    .line 88
    .line 89
    const-string v5, "offers"

    .line 90
    .line 91
    const/4 v6, 0x0

    .line 92
    const-string v7, "socialUpsell"

    .line 93
    .line 94
    const/4 v8, 0x0

    .line 95
    invoke-static/range {v3 .. v8}, Lcom/apple/android/music/utils/J0;->e(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)Landroid/content/Intent;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    invoke-virtual {v1, p0, v0}, Lcom/apple/android/music/common/BaseActivityFragment;->startActivityOrFragment(Landroid/content/Intent;I)V

    .line 100
    .line 101
    .line 102
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 103
    .line 104
    return-object p0

    .line 105
    :pswitch_4
    sget p0, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->o0:I

    .line 106
    .line 107
    new-instance p0, Lic/a;

    .line 108
    .line 109
    check-cast v1, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;

    .line 110
    .line 111
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

    .line 116
    .line 117
    .line 118
    invoke-direct {p0, v0}, Lic/a;-><init>(Landroidx/fragment/app/t;)V

    .line 119
    .line 120
    .line 121
    return-object p0

    .line 122
    :pswitch_5
    sget p0, Lcom/apple/android/music/connect/fragments/ReportConcernFragment;->c:I

    .line 123
    .line 124
    check-cast v1, Lcom/apple/android/music/connect/fragments/ReportConcernFragment;

    .line 125
    .line 126
    invoke-virtual {v1}, Lcom/apple/android/music/common/fragment/a;->finish()V

    .line 127
    .line 128
    .line 129
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 130
    .line 131
    return-object p0

    .line 132
    :pswitch_6
    check-cast v1, LU/L;

    .line 133
    .line 134
    invoke-virtual {v1}, LU/L;->h()I

    .line 135
    .line 136
    .line 137
    move-result p0

    .line 138
    if-gtz p0, :cond_2

    .line 139
    .line 140
    invoke-virtual {v1}, LU/L;->i()I

    .line 141
    .line 142
    .line 143
    move-result p0

    .line 144
    if-lez p0, :cond_3

    .line 145
    .line 146
    :cond_2
    const/4 v0, 0x1

    .line 147
    :cond_3
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 148
    .line 149
    .line 150
    move-result-object p0

    .line 151
    return-object p0

    .line 152
    :pswitch_7
    check-cast v1, Loi/a;

    .line 153
    .line 154
    invoke-interface {v1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 158
    .line 159
    return-object p0

    .line 160
    :pswitch_8
    sget-object p0, Ldk/c$a;->a:Ldk/c$a;

    .line 161
    .line 162
    new-array v0, v0, [Ldk/e;

    .line 163
    .line 164
    new-instance v2, LI/E0;

    .line 165
    .line 166
    check-cast v1, Lbk/f;

    .line 167
    .line 168
    const/4 v3, 0x2

    .line 169
    invoke-direct {v2, v1, v3}, LI/E0;-><init>(Ljava/lang/Object;I)V

    .line 170
    .line 171
    .line 172
    const-string v3, "kotlinx.serialization.Polymorphic"

    .line 173
    .line 174
    invoke-static {v3, p0, v0, v2}, Ldk/h;->c(Ljava/lang/String;Ldk/i;[Ldk/e;Loi/l;)Ldk/f;

    .line 175
    .line 176
    .line 177
    move-result-object p0

    .line 178
    iget-object v0, v1, Lbk/f;->a:Lvi/d;

    .line 179
    .line 180
    const-string v1, "context"

    .line 181
    .line 182
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    new-instance v1, Ldk/b;

    .line 186
    .line 187
    invoke-direct {v1, p0, v0}, Ldk/b;-><init>(Ldk/f;Lvi/d;)V

    .line 188
    .line 189
    .line 190
    return-object v1

    .line 191
    :pswitch_9
    check-cast v1, Lcom/apple/android/music/social/lightidentity/a;

    .line 192
    .line 193
    new-instance p0, Lbb/i;

    .line 194
    .line 195
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 196
    .line 197
    .line 198
    move-result-object v0

    .line 199
    invoke-direct {p0, v0}, Lbb/i;-><init>(Landroid/os/Bundle;)V

    .line 200
    .line 201
    .line 202
    return-object p0

    .line 203
    :pswitch_a
    check-cast v1, Landroidx/lifecycle/g0;

    .line 204
    .line 205
    invoke-static {v1}, Landroidx/lifecycle/U;->c(Landroidx/lifecycle/g0;)Landroidx/lifecycle/SavedStateHandlesVM;

    .line 206
    .line 207
    .line 208
    move-result-object p0

    .line 209
    return-object p0

    .line 210
    :pswitch_b
    check-cast v1, Lz0/t0;

    .line 211
    .line 212
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 213
    .line 214
    .line 215
    move-result-object p0

    .line 216
    check-cast p0, Loi/a;

    .line 217
    .line 218
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 219
    .line 220
    .line 221
    move-result-object p0

    .line 222
    check-cast p0, LW/L;

    .line 223
    .line 224
    return-object p0

    .line 225
    :pswitch_c
    check-cast v1, Landroidx/work/Worker;

    .line 226
    .line 227
    invoke-static {v1}, Landroidx/work/Worker;->f(Landroidx/work/Worker;)Landroidx/work/c$a;

    .line 228
    .line 229
    .line 230
    move-result-object p0

    .line 231
    return-object p0

    .line 232
    :pswitch_d
    check-cast v1, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;

    .line 233
    .line 234
    invoke-static {v1}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->n(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;)LQj/x0;

    .line 235
    .line 236
    .line 237
    move-result-object p0

    .line 238
    return-object p0

    .line 239
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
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
