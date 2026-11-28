.class public final Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;
.super Lcom/apple/android/music/commerce/fragments/F;
.source "MusicApp"

# interfaces
.implements LM9/m;


# annotations
.annotation runtime Lai/d;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment$a;,
        Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0005\u0006B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0007"
    }
    d2 = {
        "Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;",
        "Lcom/apple/android/music/commerce/fragments/F;",
        "LM9/m;",
        "<init>",
        "()V",
        "a",
        "b",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final synthetic j:I


# instance fields
.field public final b:Ljava/lang/String;

.field public c:Lcom/apple/android/music/common/views/CustomTextView;

.field public d:Lcom/apple/android/music/common/views/CustomTextView;

.field public e:Lcom/apple/android/music/common/views/NonScrollableListView;

.field public f:Landroid/view/View;

.field public g:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

.field public h:Landroidx/recyclerview/widget/RecyclerView;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/commerce/fragments/F;-><init>()V

    .line 2
    .line 3
    .line 4
    const-class v0, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;->b:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final getLoader()Lcom/apple/android/music/common/views/Loader;
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getView()Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const v0, 0x7f0a00a3

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    check-cast p0, Lcom/apple/android/music/common/views/Loader;

    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    return-object p0
.end method

.method public final j1()V
    .locals 0

    .line 1
    return-void
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 2

    .line 1
    const-string p2, "inflater"

    .line 2
    .line 3
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const p2, 0x7f0d0026

    .line 7
    .line 8
    .line 9
    const/4 p3, 0x0

    .line 10
    const/4 v0, 0x0

    .line 11
    invoke-virtual {p1, p2, p3, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const p2, 0x7f0a0a6c

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    check-cast p2, Landroidx/recyclerview/widget/RecyclerView;

    .line 23
    .line 24
    iput-object p2, p0, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;->h:Landroidx/recyclerview/widget/RecyclerView;

    .line 25
    .line 26
    const p2, 0x7f0a0a6a

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    check-cast p2, Lcom/apple/android/music/common/views/CustomTextView;

    .line 34
    .line 35
    iput-object p2, p0, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;->c:Lcom/apple/android/music/common/views/CustomTextView;

    .line 36
    .line 37
    const p2, 0x7f0a093d

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    check-cast p2, Lcom/apple/android/music/common/views/CustomTextView;

    .line 45
    .line 46
    iput-object p2, p0, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;->d:Lcom/apple/android/music/common/views/CustomTextView;

    .line 47
    .line 48
    const p2, 0x7f0a0a67

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 52
    .line 53
    .line 54
    move-result-object p2

    .line 55
    iput-object p2, p0, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;->f:Landroid/view/View;

    .line 56
    .line 57
    const p2, 0x7f0a06f3

    .line 58
    .line 59
    .line 60
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    check-cast p2, Lcom/apple/android/music/common/views/NonScrollableListView;

    .line 65
    .line 66
    iput-object p2, p0, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;->e:Lcom/apple/android/music/common/views/NonScrollableListView;

    .line 67
    .line 68
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 69
    .line 70
    .line 71
    move-result-object p2

    .line 72
    const-string v0, "null cannot be cast to non-null type androidx.lifecycle.ViewModelStoreOwner"

    .line 73
    .line 74
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    invoke-static {p2}, LMa/a$a;->a(Landroidx/fragment/app/t;)Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 78
    .line 79
    .line 80
    move-result-object p2

    .line 81
    iput-object p2, p0, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;->g:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 82
    .line 83
    if-eqz p2, :cond_0

    .line 84
    .line 85
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-virtual {p2, v0}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->parseArguments(Landroid/os/Bundle;)V

    .line 90
    .line 91
    .line 92
    :cond_0
    const/4 p2, 0x1

    .line 93
    invoke-virtual {p0, p2}, Lcom/apple/android/music/commerce/fragments/F;->showLoader(Z)V

    .line 94
    .line 95
    .line 96
    iget-object v0, p0, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;->g:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 97
    .line 98
    invoke-static {v0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    .line 99
    .line 100
    .line 101
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    iget-object v0, p0, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;->g:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 105
    .line 106
    if-eqz v0, :cond_2

    .line 107
    .line 108
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->showDetailsForSubscription()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    if-eqz v0, :cond_2

    .line 113
    .line 114
    iget-object v1, p0, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;->g:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 115
    .line 116
    if-eqz v1, :cond_1

    .line 117
    .line 118
    invoke-virtual {v1, v0}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->loadSubscriptionDetails(Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    sget-object p3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 122
    .line 123
    :cond_1
    if-nez p3, :cond_5

    .line 124
    .line 125
    :cond_2
    iget-object p3, p0, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;->g:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 126
    .line 127
    if-eqz p3, :cond_3

    .line 128
    .line 129
    invoke-virtual {p3}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->isReady()Z

    .line 130
    .line 131
    .line 132
    move-result p3

    .line 133
    if-ne p3, p2, :cond_3

    .line 134
    .line 135
    iget-object p2, p0, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;->g:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 136
    .line 137
    if-eqz p2, :cond_5

    .line 138
    .line 139
    invoke-virtual {p2}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->loadSubscriptionData()V

    .line 140
    .line 141
    .line 142
    goto :goto_0

    .line 143
    :cond_3
    iget-object p2, p0, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;->g:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 144
    .line 145
    if-eqz p2, :cond_4

    .line 146
    .line 147
    invoke-virtual {p2}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->restartService()V

    .line 148
    .line 149
    .line 150
    :cond_4
    iget-object p2, p0, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;->g:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 151
    .line 152
    if-eqz p2, :cond_5

    .line 153
    .line 154
    invoke-virtual {p2}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->getIsReadyLiveData()Landroidx/lifecycle/H;

    .line 155
    .line 156
    .line 157
    move-result-object p2

    .line 158
    if-eqz p2, :cond_5

    .line 159
    .line 160
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 161
    .line 162
    .line 163
    move-result-object p3

    .line 164
    new-instance v0, LSa/L;

    .line 165
    .line 166
    const/4 v1, 0x6

    .line 167
    invoke-direct {v0, p0, v1}, LSa/L;-><init>(Ljava/lang/Object;I)V

    .line 168
    .line 169
    .line 170
    new-instance v1, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment$sam$androidx_lifecycle_Observer$0;

    .line 171
    .line 172
    invoke-direct {v1, v0}, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {p2, p3, v1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 176
    .line 177
    .line 178
    :cond_5
    :goto_0
    iget-object p2, p0, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;->g:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 179
    .line 180
    if-eqz p2, :cond_6

    .line 181
    .line 182
    invoke-virtual {p2}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->getSubscriptionsLiveData()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 183
    .line 184
    .line 185
    move-result-object p2

    .line 186
    if-eqz p2, :cond_6

    .line 187
    .line 188
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 189
    .line 190
    .line 191
    move-result-object p3

    .line 192
    new-instance v0, LSa/J;

    .line 193
    .line 194
    const/4 v1, 0x2

    .line 195
    invoke-direct {v0, p0, v1}, LSa/J;-><init>(Ljava/lang/Object;I)V

    .line 196
    .line 197
    .line 198
    new-instance v1, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment$sam$androidx_lifecycle_Observer$0;

    .line 199
    .line 200
    invoke-direct {v1, v0}, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 201
    .line 202
    .line 203
    invoke-virtual {p2, p3, v1}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 204
    .line 205
    .line 206
    :cond_6
    iget-object p2, p0, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;->g:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 207
    .line 208
    if-eqz p2, :cond_7

    .line 209
    .line 210
    invoke-virtual {p2}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->getSubscriptionDetailLiveData()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 211
    .line 212
    .line 213
    move-result-object p2

    .line 214
    if-eqz p2, :cond_7

    .line 215
    .line 216
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 217
    .line 218
    .line 219
    move-result-object p3

    .line 220
    new-instance v0, LF7/r;

    .line 221
    .line 222
    const/16 v1, 0xa

    .line 223
    .line 224
    invoke-direct {v0, p0, v1}, LF7/r;-><init>(Ljava/lang/Object;I)V

    .line 225
    .line 226
    .line 227
    new-instance v1, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment$sam$androidx_lifecycle_Observer$0;

    .line 228
    .line 229
    invoke-direct {v1, v0}, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 230
    .line 231
    .line 232
    invoke-virtual {p2, p3, v1}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 233
    .line 234
    .line 235
    :cond_7
    iget-object p2, p0, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;->g:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 236
    .line 237
    if-eqz p2, :cond_8

    .line 238
    .line 239
    invoke-virtual {p2}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->getStartIntentLiveData()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 240
    .line 241
    .line 242
    move-result-object p2

    .line 243
    if-eqz p2, :cond_8

    .line 244
    .line 245
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 246
    .line 247
    .line 248
    move-result-object p3

    .line 249
    new-instance v0, LO/g1;

    .line 250
    .line 251
    const/4 v1, 0x7

    .line 252
    invoke-direct {v0, p0, v1}, LO/g1;-><init>(Ljava/lang/Object;I)V

    .line 253
    .line 254
    .line 255
    new-instance p0, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment$sam$androidx_lifecycle_Observer$0;

    .line 256
    .line 257
    invoke-direct {p0, v0}, Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 258
    .line 259
    .line 260
    invoke-virtual {p2, p3, p0}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 261
    .line 262
    .line 263
    :cond_8
    return-object p1
.end method
