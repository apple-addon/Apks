.class public final synthetic Lb9/m;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lb9/m;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lb9/m;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Lb9/m;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, Lb9/m;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast p1, LO1/c;

    .line 9
    .line 10
    check-cast v0, Loi/a;

    .line 11
    .line 12
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    check-cast p0, LU0/c;

    .line 17
    .line 18
    return-object p0

    .line 19
    :pswitch_0
    check-cast p1, Lz0/S;

    .line 20
    .line 21
    const-string p0, "$this$DisposableEffect"

    .line 22
    .line 23
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    new-instance p0, Lkotlin/Pair;

    .line 27
    .line 28
    const-string p1, "name"

    .line 29
    .line 30
    const-string v1, "Artist Upcoming Concerts"

    .line 31
    .line 32
    invoke-direct {p0, p1, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    invoke-static {p0}, Lbi/G;->o(Lkotlin/Pair;)Ljava/util/Map;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-static {v0, p0}, Lcom/apple/android/music/metrics/c;->i(Ljava/lang/Object;Ljava/util/Map;)V

    .line 40
    .line 41
    .line 42
    new-instance p0, Lk8/h;

    .line 43
    .line 44
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 45
    .line 46
    .line 47
    return-object p0

    .line 48
    :pswitch_1
    check-cast v0, Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 49
    .line 50
    check-cast p1, Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 51
    .line 52
    invoke-static {v0, p1}, Lcom/apple/android/music/storeapi/stores/UserProfileStore;->a(Lcom/apple/android/music/storeapi/model/UserProfile;Lcom/apple/android/music/storeapi/model/UserProfile;)Z

    .line 53
    .line 54
    .line 55
    move-result p0

    .line 56
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    return-object p0

    .line 61
    :pswitch_2
    check-cast p1, Ljava/lang/Integer;

    .line 62
    .line 63
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 64
    .line 65
    .line 66
    move-result p0

    .line 67
    sget v1, Lcom/apple/android/music/settings2/fragment/SDKLinkedAppsSettingsFragment;->b:I

    .line 68
    .line 69
    check-cast v0, Lcom/apple/android/music/settings2/fragment/SDKLinkedAppsSettingsFragment;

    .line 70
    .line 71
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    if-nez v0, :cond_0

    .line 76
    .line 77
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_0
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    const v2, 0x7f120026

    .line 89
    .line 90
    .line 91
    invoke-virtual {v1, v2, p0, p1}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    const/4 p1, 0x0

    .line 96
    invoke-static {v0, p0, p1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    invoke-virtual {p0}, Landroid/widget/Toast;->show()V

    .line 101
    .line 102
    .line 103
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 104
    .line 105
    :goto_0
    return-object p0

    .line 106
    :pswitch_3
    check-cast p1, Lcom/apple/android/music/utils/K0;

    .line 107
    .line 108
    sget p0, Lcom/apple/android/music/settings/activity/AccountSettingsSubscriptionActivity;->U0:I

    .line 109
    .line 110
    const/4 p0, 0x1

    .line 111
    check-cast v0, Lcom/apple/android/music/settings/activity/AccountSettingsSubscriptionActivity;

    .line 112
    .line 113
    invoke-virtual {v0, p0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->o0(Z)V

    .line 114
    .line 115
    .line 116
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {v0, p1}, Lcom/apple/android/music/commerce/activities/p;->W(Lcom/apple/android/music/utils/K0;)V

    .line 120
    .line 121
    .line 122
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 123
    .line 124
    return-object p0

    .line 125
    :pswitch_4
    check-cast p1, Lcom/apple/android/music/player/a;

    .line 126
    .line 127
    check-cast v0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;

    .line 128
    .line 129
    iget-object p0, v0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->i0:Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;

    .line 130
    .line 131
    if-eqz p0, :cond_1

    .line 132
    .line 133
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {p0, p1}, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->setPlaybackState(Lcom/apple/android/music/player/a;)V

    .line 137
    .line 138
    .line 139
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 140
    .line 141
    return-object p0

    .line 142
    :pswitch_5
    check-cast p1, Ljava/lang/Integer;

    .line 143
    .line 144
    check-cast v0, Lcom/apple/android/music/profiles/GenericProfileFragment;

    .line 145
    .line 146
    iget-object p0, v0, Lcom/apple/android/music/profiles/GenericProfileFragment;->d:Landroid/view/View;

    .line 147
    .line 148
    if-eqz p0, :cond_3

    .line 149
    .line 150
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 151
    .line 152
    .line 153
    move-result-object v1

    .line 154
    if-eqz v1, :cond_2

    .line 155
    .line 156
    check-cast v1, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 157
    .line 158
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 159
    .line 160
    .line 161
    move-result p1

    .line 162
    invoke-virtual {v0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    invoke-static {v0}, Lcom/apple/android/music/utils/f1;->d(Landroid/content/Context;)I

    .line 167
    .line 168
    .line 169
    move-result v0

    .line 170
    add-int/2addr v0, p1

    .line 171
    iput v0, v1, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 172
    .line 173
    invoke-virtual {p0, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 174
    .line 175
    .line 176
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 177
    .line 178
    return-object p0

    .line 179
    :cond_2
    new-instance p0, Ljava/lang/NullPointerException;

    .line 180
    .line 181
    const-string p1, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams"

    .line 182
    .line 183
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 184
    .line 185
    .line 186
    throw p0

    .line 187
    :cond_3
    const-string p0, "classicalPrestoTooltipViewLayout"

    .line 188
    .line 189
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    const/4 p0, 0x0

    .line 193
    throw p0

    .line 194
    :pswitch_6
    check-cast v0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;

    .line 195
    .line 196
    check-cast p1, Lcom/apple/android/music/common/v0;

    .line 197
    .line 198
    invoke-static {v0, p1}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->a(Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;Lcom/apple/android/music/common/v0;)Lkotlin/Unit;

    .line 199
    .line 200
    .line 201
    move-result-object p0

    .line 202
    return-object p0

    .line 203
    :pswitch_7
    check-cast p1, Ljava/util/List;

    .line 204
    .line 205
    check-cast v0, Lcom/google/android/material/tabs/c;

    .line 206
    .line 207
    iget-boolean p0, v0, Lcom/google/android/material/tabs/c;->g:Z

    .line 208
    .line 209
    if-nez p0, :cond_4

    .line 210
    .line 211
    invoke-virtual {v0}, Lcom/google/android/material/tabs/c;->a()V

    .line 212
    .line 213
    .line 214
    :cond_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 215
    .line 216
    return-object p0

    .line 217
    :pswitch_8
    check-cast p1, Ljava/lang/String;

    .line 218
    .line 219
    const-string p0, "it"

    .line 220
    .line 221
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 222
    .line 223
    .line 224
    sget p0, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationNameFragment;->e:I

    .line 225
    .line 226
    check-cast v0, Lz0/t0;

    .line 227
    .line 228
    invoke-interface {v0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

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
