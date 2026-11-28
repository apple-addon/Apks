.class public final Lcom/apple/android/music/sdk/SDKLandingFragment;
.super Landroidx/fragment/app/DialogFragment;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/sdk/SDKLandingFragment$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Lcom/apple/android/music/sdk/SDKLandingFragment;",
        "Landroidx/fragment/app/DialogFragment;",
        "<init>",
        "()V",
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


# instance fields
.field public final a:Landroidx/lifecycle/d0;

.field public b:Lcom/apple/android/music/sdk/SdkLandingViewModel$d;

.field public c:Ljava/lang/String;

.field public d:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    const v0, 0x7f0d07a7

    .line 2
    .line 3
    .line 4
    invoke-direct {p0, v0}, Landroidx/fragment/app/DialogFragment;-><init>(I)V

    .line 5
    .line 6
    .line 7
    new-instance v0, Lcom/apple/android/music/sdk/SDKLandingFragment$d;

    .line 8
    .line 9
    invoke-direct {v0, p0}, Lcom/apple/android/music/sdk/SDKLandingFragment$d;-><init>(Lcom/apple/android/music/sdk/SDKLandingFragment;)V

    .line 10
    .line 11
    .line 12
    sget-object v1, Lai/m;->NONE:Lai/m;

    .line 13
    .line 14
    new-instance v2, Lcom/apple/android/music/sdk/SDKLandingFragment$e;

    .line 15
    .line 16
    invoke-direct {v2, v0}, Lcom/apple/android/music/sdk/SDKLandingFragment$e;-><init>(Lcom/apple/android/music/sdk/SDKLandingFragment$d;)V

    .line 17
    .line 18
    .line 19
    invoke-static {v1, v2}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    sget-object v1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 24
    .line 25
    const-class v2, Lcom/apple/android/music/sdk/SdkLandingViewModel;

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    new-instance v2, Lcom/apple/android/music/sdk/SDKLandingFragment$f;

    .line 32
    .line 33
    invoke-direct {v2, v0}, Lcom/apple/android/music/sdk/SDKLandingFragment$f;-><init>(Lai/k;)V

    .line 34
    .line 35
    .line 36
    new-instance v3, Lcom/apple/android/music/sdk/SDKLandingFragment$g;

    .line 37
    .line 38
    invoke-direct {v3, v0}, Lcom/apple/android/music/sdk/SDKLandingFragment$g;-><init>(Lai/k;)V

    .line 39
    .line 40
    .line 41
    new-instance v4, Lcom/apple/android/music/sdk/SDKLandingFragment$h;

    .line 42
    .line 43
    invoke-direct {v4, p0, v0}, Lcom/apple/android/music/sdk/SDKLandingFragment$h;-><init>(Lcom/apple/android/music/sdk/SDKLandingFragment;Lai/k;)V

    .line 44
    .line 45
    .line 46
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    iput-object v0, p0, Lcom/apple/android/music/sdk/SDKLandingFragment;->a:Landroidx/lifecycle/d0;

    .line 51
    .line 52
    const-string v0, ""

    .line 53
    .line 54
    iput-object v0, p0, Lcom/apple/android/music/sdk/SDKLandingFragment;->c:Ljava/lang/String;

    .line 55
    .line 56
    return-void
.end method

.method public static e1(LCa/d;)Landroid/content/Intent;
    .locals 2

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "music_user_token_error"

    .line 7
    .line 8
    invoke-virtual {p0}, LCa/d;->a()I

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    invoke-virtual {v0, v1, p0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    const-string v0, "putExtra(...)"

    .line 17
    .line 18
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    return-object p0
.end method


# virtual methods
.method public final d1(ILandroid/content/Intent;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/sdk/SDKLandingFragment;->a:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/apple/android/music/sdk/SdkLandingViewModel;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/apple/android/music/sdk/SdkLandingViewModel;->processResult()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    const-string v1, "sdk_auth_result_key"

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const/4 v0, 0x0

    .line 30
    :goto_0
    if-eqz v0, :cond_2

    .line 31
    .line 32
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {v1}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    new-instance v2, Landroid/os/Bundle;

    .line 41
    .line 42
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 43
    .line 44
    .line 45
    const-string v3, "sdk_auth_result_code"

    .line 46
    .line 47
    invoke-virtual {v2, v3, p1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 48
    .line 49
    .line 50
    const-string p1, "sdk_auth_result_data"

    .line 51
    .line 52
    invoke-virtual {v2, p1, p2}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 53
    .line 54
    .line 55
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 56
    .line 57
    invoke-virtual {v1, v0, v2}, Landroidx/fragment/app/G;->g0(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 58
    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_2
    sget-object v0, Lcom/apple/android/music/navigation/deeplink/A;->a:Lcom/apple/android/music/navigation/deeplink/A;

    .line 62
    .line 63
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    const-string v2, "requireActivity(...)"

    .line 68
    .line 69
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 73
    .line 74
    .line 75
    invoke-static {p1, p2, v1}, Lcom/apple/android/music/navigation/deeplink/A;->c(ILandroid/content/Intent;Landroidx/fragment/app/t;)V

    .line 76
    .line 77
    .line 78
    :goto_1
    invoke-static {p0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    iget-object p0, p0, LO4/w;->b:LR4/m;

    .line 83
    .line 84
    const p1, 0x7f0a0970

    .line 85
    .line 86
    .line 87
    const/4 p2, 0x1

    .line 88
    invoke-virtual {p0, p1, p2}, LR4/m;->l(IZ)Z

    .line 89
    .line 90
    .line 91
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/DialogFragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const p1, 0x7f15001f

    .line 5
    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-virtual {p0, v0, p1}, Landroidx/fragment/app/DialogFragment;->setStyle(II)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Landroidx/fragment/app/DialogFragment;->setCancelable(Z)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 6

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2}, Landroidx/fragment/app/o;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const/4 p2, 0x0

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    const-string v0, "sdk_app_package"

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move-object p1, p2

    .line 24
    :goto_0
    iput-object p1, p0, Lcom/apple/android/music/sdk/SDKLandingFragment;->d:Ljava/lang/String;

    .line 25
    .line 26
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    const-string v1, "sdk_app_name"

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    move-object v0, p2

    .line 40
    :goto_1
    if-eqz p1, :cond_3

    .line 41
    .line 42
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    if-nez v1, :cond_2

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_2
    :try_start_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-virtual {v1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    const/16 v2, 0x80

    .line 58
    .line 59
    invoke-virtual {v1, p1, v2}, Landroid/content/pm/PackageManager;->getApplicationInfo(Ljava/lang/String;I)Landroid/content/pm/ApplicationInfo;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    const-string v1, "getApplicationInfo(...)"

    .line 64
    .line 65
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    invoke-virtual {v1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    invoke-virtual {v1, p1}, Landroid/content/pm/PackageManager;->getApplicationLabel(Landroid/content/pm/ApplicationInfo;)Ljava/lang/CharSequence;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p1
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 84
    goto :goto_3

    .line 85
    :catch_0
    :cond_3
    :goto_2
    if-nez v0, :cond_4

    .line 86
    .line 87
    const-string v0, ""

    .line 88
    .line 89
    :cond_4
    move-object p1, v0

    .line 90
    :goto_3
    iput-object p1, p0, Lcom/apple/android/music/sdk/SDKLandingFragment;->c:Ljava/lang/String;

    .line 91
    .line 92
    new-instance p1, Lcom/apple/android/music/sdk/SdkLandingViewModel$d;

    .line 93
    .line 94
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    if-eqz v0, :cond_5

    .line 99
    .line 100
    const-string v1, "developer_token"

    .line 101
    .line 102
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    goto :goto_4

    .line 107
    :cond_5
    move-object v0, p2

    .line 108
    :goto_4
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    if-eqz v1, :cond_6

    .line 113
    .line 114
    const-string v2, "buyParams"

    .line 115
    .line 116
    invoke-virtual {v1, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    goto :goto_5

    .line 121
    :cond_6
    move-object v1, p2

    .line 122
    :goto_5
    iget-object v2, p0, Lcom/apple/android/music/sdk/SDKLandingFragment;->d:Ljava/lang/String;

    .line 123
    .line 124
    const/4 v3, 0x0

    .line 125
    if-eqz v2, :cond_8

    .line 126
    .line 127
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 128
    .line 129
    .line 130
    move-result v4

    .line 131
    if-nez v4, :cond_7

    .line 132
    .line 133
    goto :goto_6

    .line 134
    :cond_7
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 135
    .line 136
    .line 137
    move-result-object v4

    .line 138
    const-string v5, "requireContext(...)"

    .line 139
    .line 140
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {v4}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 144
    .line 145
    .line 146
    move-result-object v5

    .line 147
    invoke-virtual {v4}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v4

    .line 151
    invoke-virtual {v5, v4, v2}, Landroid/content/pm/PackageManager;->checkSignatures(Ljava/lang/String;Ljava/lang/String;)I

    .line 152
    .line 153
    .line 154
    move-result v2

    .line 155
    if-nez v2, :cond_8

    .line 156
    .line 157
    const/4 v3, 0x1

    .line 158
    :cond_8
    :goto_6
    invoke-direct {p1, v0, v1, v3}, Lcom/apple/android/music/sdk/SdkLandingViewModel$d;-><init>(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 159
    .line 160
    .line 161
    iput-object p1, p0, Lcom/apple/android/music/sdk/SDKLandingFragment;->b:Lcom/apple/android/music/sdk/SdkLandingViewModel$d;

    .line 162
    .line 163
    invoke-virtual {p0}, Landroidx/fragment/app/DialogFragment;->requireComponentDialog()Le/m;

    .line 164
    .line 165
    .line 166
    move-result-object p1

    .line 167
    iget-object p1, p1, Le/m;->c:Le/y;

    .line 168
    .line 169
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    const-string v1, "getViewLifecycleOwner(...)"

    .line 174
    .line 175
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    new-instance v2, Lcom/apple/android/music/sdk/SDKLandingFragment$b;

    .line 179
    .line 180
    invoke-direct {v2, p0}, Lcom/apple/android/music/sdk/SDKLandingFragment$b;-><init>(Lcom/apple/android/music/sdk/SDKLandingFragment;)V

    .line 181
    .line 182
    .line 183
    invoke-virtual {p1, v0, v2}, Le/y;->a(Landroidx/lifecycle/C;Le/t;)V

    .line 184
    .line 185
    .line 186
    new-instance p1, LCa/c;

    .line 187
    .line 188
    const/4 v0, 0x0

    .line 189
    invoke-direct {p1, p0, v0}, LCa/c;-><init>(Ljava/lang/Object;I)V

    .line 190
    .line 191
    .line 192
    const-string v0, "sdk_approve_access_consent"

    .line 193
    .line 194
    invoke-static {p0, v0, p1}, Lk8/V;->e(Landroidx/fragment/app/o;Ljava/lang/String;Loi/p;)V

    .line 195
    .line 196
    .line 197
    invoke-static {p0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 198
    .line 199
    .line 200
    move-result-object p1

    .line 201
    iget-object p1, p1, LO4/w;->b:LR4/m;

    .line 202
    .line 203
    const v0, 0x7f0a0970

    .line 204
    .line 205
    .line 206
    invoke-virtual {p1, v0}, LR4/m;->e(I)LO4/s;

    .line 207
    .line 208
    .line 209
    move-result-object p1

    .line 210
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 211
    .line 212
    .line 213
    move-result-object v0

    .line 214
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 215
    .line 216
    .line 217
    invoke-static {v0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 218
    .line 219
    .line 220
    move-result-object v0

    .line 221
    new-instance v1, Lcom/apple/android/music/sdk/SDKLandingFragment$c;

    .line 222
    .line 223
    invoke-direct {v1, p1, p0, p2}, Lcom/apple/android/music/sdk/SDKLandingFragment$c;-><init>(LO4/s;Lcom/apple/android/music/sdk/SDKLandingFragment;Lkotlin/coroutines/Continuation;)V

    .line 224
    .line 225
    .line 226
    const/4 p1, 0x3

    .line 227
    invoke-static {v0, p2, p2, v1, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 228
    .line 229
    .line 230
    iget-object p1, p0, Lcom/apple/android/music/sdk/SDKLandingFragment;->a:Landroidx/lifecycle/d0;

    .line 231
    .line 232
    invoke-virtual {p1}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 233
    .line 234
    .line 235
    move-result-object p1

    .line 236
    check-cast p1, Lcom/apple/android/music/sdk/SdkLandingViewModel;

    .line 237
    .line 238
    iget-object p0, p0, Lcom/apple/android/music/sdk/SDKLandingFragment;->b:Lcom/apple/android/music/sdk/SdkLandingViewModel$d;

    .line 239
    .line 240
    if-eqz p0, :cond_9

    .line 241
    .line 242
    invoke-virtual {p1, p0}, Lcom/apple/android/music/sdk/SdkLandingViewModel;->execute(Lcom/apple/android/music/sdk/SdkLandingViewModel$d;)V

    .line 243
    .line 244
    .line 245
    return-void

    .line 246
    :cond_9
    const-string p0, "request"

    .line 247
    .line 248
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 249
    .line 250
    .line 251
    throw p2
.end method
