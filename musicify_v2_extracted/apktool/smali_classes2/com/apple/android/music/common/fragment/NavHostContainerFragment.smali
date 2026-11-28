.class public final Lcom/apple/android/music/common/fragment/NavHostContainerFragment;
.super Landroidx/fragment/app/o;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/common/fragment/NavHostContainerFragment$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Lcom/apple/android/music/common/fragment/NavHostContainerFragment;",
        "Landroidx/fragment/app/o;",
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
.field public a:LM9/d;

.field public b:Lcom/apple/android/music/common/z;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/o;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final d1(LO4/J;Z)V
    .locals 3
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "RestrictedApi"
        }
    .end annotation

    .line 1
    iget-object p1, p1, LO4/w;->b:LR4/m;

    .line 2
    .line 3
    iget-object p1, p1, LR4/m;->h:LQj/l0;

    .line 4
    .line 5
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "getViewLifecycleOwner(...)"

    .line 10
    .line 11
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-static {v0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    new-instance v1, Lcom/apple/android/music/common/fragment/y;

    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    invoke-direct {v1, p1, p0, p2, v2}, Lcom/apple/android/music/common/fragment/y;-><init>(LQj/l0;Lcom/apple/android/music/common/fragment/NavHostContainerFragment;ZLkotlin/coroutines/Continuation;)V

    .line 22
    .line 23
    .line 24
    const/4 p0, 0x3

    .line 25
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public final e1(LM9/d;)Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const v0, 0x7f0a0834

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroidx/fragment/app/G;->D(I)Landroidx/fragment/app/o;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    instance-of v0, p0, Landroidx/navigation/fragment/NavHostFragment;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    check-cast p0, Landroidx/navigation/fragment/NavHostFragment;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move-object p0, v1

    .line 21
    :goto_0
    if-eqz p0, :cond_1

    .line 22
    .line 23
    invoke-virtual {p0}, Landroidx/navigation/fragment/NavHostFragment;->d1()LO4/J;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    :cond_1
    if-eqz v1, :cond_2

    .line 28
    .line 29
    invoke-virtual {v1, p1}, LO4/w;->h(LO4/w$b;)V

    .line 30
    .line 31
    .line 32
    const/4 p0, 0x1

    .line 33
    return p0

    .line 34
    :cond_2
    const/4 p0, 0x0

    .line 35
    return p0
.end method

.method public final f1(LO4/J;LO4/H;)LM9/d;
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Lcom/apple/android/music/common/MainActivity;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    check-cast v0, Lcom/apple/android/music/common/MainActivity;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object v0, v2

    .line 14
    :goto_0
    if-eqz v0, :cond_1

    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/apple/android/music/common/MainActivity;->f1()Landroidx/drawerlayout/widget/DrawerLayout;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    :cond_1
    new-instance v0, Lcom/apple/android/music/common/fragment/x;

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    invoke-direct {v0, p0, v1, p1}, Lcom/apple/android/music/common/fragment/x;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    new-instance v1, Ljava/util/HashSet;

    .line 27
    .line 28
    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    .line 29
    .line 30
    .line 31
    sget v3, LO4/H;->h:I

    .line 32
    .line 33
    invoke-static {p2}, LO4/H$a;->a(LO4/H;)LO4/G;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    iget-object p2, p2, LO4/G;->b:LR4/o;

    .line 38
    .line 39
    iget p2, p2, LR4/o;->e:I

    .line 40
    .line 41
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    invoke-virtual {v1, p2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    new-instance p2, Lcom/apple/android/music/common/fragment/z;

    .line 49
    .line 50
    invoke-direct {p2, v0}, Lcom/apple/android/music/common/fragment/z;-><init>(Lcom/apple/android/music/common/fragment/x;)V

    .line 51
    .line 52
    .line 53
    new-instance v0, LS4/a;

    .line 54
    .line 55
    invoke-direct {v0, v1, v2, p2}, LS4/a;-><init>(Ljava/util/HashSet;LH2/c;LS4/a$a;)V

    .line 56
    .line 57
    .line 58
    new-instance p2, LM9/d;

    .line 59
    .line 60
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    const-string v1, "requireActivity(...)"

    .line 65
    .line 66
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    invoke-direct {p2, p0, v0}, LM9/d;-><init>(Landroidx/fragment/app/t;LS4/a;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p1, p2}, LO4/w;->a(LO4/w$b;)V

    .line 73
    .line 74
    .line 75
    return-object p2
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 7

    .line 1
    const-string p3, "inflater"

    .line 2
    .line 3
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p3, Landroidx/databinding/g;->b:Lq8/W2;

    .line 7
    .line 8
    const v0, 0x7f0d024c

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-static {p1, v0, p2, v1, p3}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Lq8/T4;

    .line 17
    .line 18
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    const p3, 0x7f0a0834

    .line 23
    .line 24
    .line 25
    invoke-virtual {p2, p3}, Landroidx/fragment/app/G;->D(I)Landroidx/fragment/app/o;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    instance-of p3, p2, Landroidx/navigation/fragment/NavHostFragment;

    .line 30
    .line 31
    const/4 v0, 0x0

    .line 32
    if-eqz p3, :cond_0

    .line 33
    .line 34
    check-cast p2, Landroidx/navigation/fragment/NavHostFragment;

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    move-object p2, v0

    .line 38
    :goto_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 39
    .line 40
    .line 41
    move-result-object p3

    .line 42
    instance-of v2, p3, Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 43
    .line 44
    if-eqz v2, :cond_1

    .line 45
    .line 46
    check-cast p3, Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_1
    move-object p3, v0

    .line 50
    :goto_1
    const/4 v2, 0x1

    .line 51
    if-eqz p3, :cond_2

    .line 52
    .line 53
    if-eqz p2, :cond_2

    .line 54
    .line 55
    invoke-virtual {p2}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    if-eqz v3, :cond_2

    .line 60
    .line 61
    iget-object p3, p3, Lcom/apple/android/music/common/activity/TopNavigationActivity;->Y0:Lcom/apple/android/music/common/activity/TopNavigationActivity$a;

    .line 62
    .line 63
    invoke-virtual {v3, p3, v2}, Landroidx/fragment/app/G;->Y(Landroidx/fragment/app/G$m;Z)V

    .line 64
    .line 65
    .line 66
    :cond_2
    if-eqz p2, :cond_3

    .line 67
    .line 68
    invoke-virtual {p2}, Landroidx/navigation/fragment/NavHostFragment;->d1()LO4/J;

    .line 69
    .line 70
    .line 71
    move-result-object p3

    .line 72
    if-eqz p3, :cond_3

    .line 73
    .line 74
    iget-object v3, p3, LO4/w;->b:LR4/m;

    .line 75
    .line 76
    iget-object v4, v3, LR4/m;->s:LO4/T;

    .line 77
    .line 78
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 79
    .line 80
    .line 81
    const-class v5, Landroidx/navigation/fragment/FragmentNavigator;

    .line 82
    .line 83
    invoke-static {v5}, LO4/T$a;->a(Ljava/lang/Class;)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v5

    .line 87
    invoke-virtual {v4, v5}, LO4/T;->b(Ljava/lang/String;)LO4/S;

    .line 88
    .line 89
    .line 90
    move-result-object v4

    .line 91
    check-cast v4, Landroidx/navigation/fragment/FragmentNavigator;

    .line 92
    .line 93
    instance-of v4, v4, LM9/n;

    .line 94
    .line 95
    if-nez v4, :cond_4

    .line 96
    .line 97
    new-instance v4, LM9/n;

    .line 98
    .line 99
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 100
    .line 101
    .line 102
    move-result-object v5

    .line 103
    const-string v6, "requireContext(...)"

    .line 104
    .line 105
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {p2}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 109
    .line 110
    .line 111
    move-result-object p2

    .line 112
    const-string v6, "getChildFragmentManager(...)"

    .line 113
    .line 114
    invoke-static {p2, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    invoke-direct {v4, v5, p2}, LM9/n;-><init>(Landroid/content/Context;Landroidx/fragment/app/G;)V

    .line 118
    .line 119
    .line 120
    iget-object p2, v3, LR4/m;->s:LO4/T;

    .line 121
    .line 122
    invoke-virtual {p2, v4}, LO4/T;->a(LO4/S;)V

    .line 123
    .line 124
    .line 125
    goto :goto_2

    .line 126
    :cond_3
    move-object p3, v0

    .line 127
    :cond_4
    :goto_2
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 128
    .line 129
    .line 130
    move-result-object p2

    .line 131
    if-eqz p2, :cond_5

    .line 132
    .line 133
    sget-object v3, LM9/p;->a:LM9/p;

    .line 134
    .line 135
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 136
    .line 137
    .line 138
    sget-object v3, LM9/p;->d:Ljava/lang/String;

    .line 139
    .line 140
    const-class v4, Lcom/apple/android/music/common/z;

    .line 141
    .line 142
    invoke-static {p2, v3, v4}, Lcom/apple/android/music/utils/ExtensionsKt;->l(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;)Ljava/io/Serializable;

    .line 143
    .line 144
    .line 145
    move-result-object p2

    .line 146
    check-cast p2, Lcom/apple/android/music/common/z;

    .line 147
    .line 148
    goto :goto_3

    .line 149
    :cond_5
    move-object p2, v0

    .line 150
    :goto_3
    iput-object p2, p0, Lcom/apple/android/music/common/fragment/NavHostContainerFragment;->b:Lcom/apple/android/music/common/z;

    .line 151
    .line 152
    if-eqz p3, :cond_c

    .line 153
    .line 154
    invoke-virtual {p3}, LO4/w;->c()LO4/K;

    .line 155
    .line 156
    .line 157
    move-result-object p2

    .line 158
    if-eqz p2, :cond_c

    .line 159
    .line 160
    iget-object v3, p0, Lcom/apple/android/music/common/fragment/NavHostContainerFragment;->b:Lcom/apple/android/music/common/z;

    .line 161
    .line 162
    if-nez v3, :cond_6

    .line 163
    .line 164
    const/4 v3, -0x1

    .line 165
    goto :goto_4

    .line 166
    :cond_6
    sget-object v4, Lcom/apple/android/music/common/fragment/NavHostContainerFragment$a;->a:[I

    .line 167
    .line 168
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 169
    .line 170
    .line 171
    move-result v3

    .line 172
    aget v3, v4, v3

    .line 173
    .line 174
    :goto_4
    if-eq v3, v2, :cond_b

    .line 175
    .line 176
    const/4 v2, 0x2

    .line 177
    if-eq v3, v2, :cond_a

    .line 178
    .line 179
    const/4 v2, 0x3

    .line 180
    if-eq v3, v2, :cond_9

    .line 181
    .line 182
    const/4 v2, 0x4

    .line 183
    if-eq v3, v2, :cond_8

    .line 184
    .line 185
    const/4 v2, 0x5

    .line 186
    if-ne v3, v2, :cond_7

    .line 187
    .line 188
    const v2, 0x7f110006

    .line 189
    .line 190
    .line 191
    goto :goto_5

    .line 192
    :cond_7
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 193
    .line 194
    iget-object p0, p0, Lcom/apple/android/music/common/fragment/NavHostContainerFragment;->b:Lcom/apple/android/music/common/z;

    .line 195
    .line 196
    new-instance p2, Ljava/lang/StringBuilder;

    .line 197
    .line 198
    const-string p3, "Unrecognized BottomTab: "

    .line 199
    .line 200
    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 201
    .line 202
    .line 203
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 204
    .line 205
    .line 206
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object p0

    .line 210
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 211
    .line 212
    .line 213
    throw p1

    .line 214
    :cond_8
    const v2, 0x7f110002

    .line 215
    .line 216
    .line 217
    goto :goto_5

    .line 218
    :cond_9
    const v2, 0x7f110005

    .line 219
    .line 220
    .line 221
    goto :goto_5

    .line 222
    :cond_a
    const v2, 0x7f110004

    .line 223
    .line 224
    .line 225
    goto :goto_5

    .line 226
    :cond_b
    const v2, 0x7f110001

    .line 227
    .line 228
    .line 229
    :goto_5
    invoke-virtual {p2, v2}, LO4/K;->b(I)LO4/H;

    .line 230
    .line 231
    .line 232
    move-result-object p2

    .line 233
    goto :goto_6

    .line 234
    :cond_c
    move-object p2, v0

    .line 235
    :goto_6
    if-eqz p3, :cond_d

    .line 236
    .line 237
    invoke-virtual {p3}, LO4/w;->c()LO4/K;

    .line 238
    .line 239
    .line 240
    move-result-object v2

    .line 241
    if-eqz v2, :cond_d

    .line 242
    .line 243
    const v3, 0x7f110003

    .line 244
    .line 245
    .line 246
    invoke-virtual {v2, v3}, LO4/K;->b(I)LO4/H;

    .line 247
    .line 248
    .line 249
    move-result-object v2

    .line 250
    if-eqz p2, :cond_d

    .line 251
    .line 252
    invoke-virtual {p2, v2}, LO4/H;->u(LO4/H;)V

    .line 253
    .line 254
    .line 255
    :cond_d
    if-eqz p2, :cond_11

    .line 256
    .line 257
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 258
    .line 259
    .line 260
    move-result-object v2

    .line 261
    iget-object v3, p3, LO4/w;->b:LR4/m;

    .line 262
    .line 263
    invoke-virtual {v3, p2, v2}, LR4/m;->r(LO4/H;Landroid/os/Bundle;)V

    .line 264
    .line 265
    .line 266
    invoke-virtual {p0, p3, v1}, Lcom/apple/android/music/common/fragment/NavHostContainerFragment;->d1(LO4/J;Z)V

    .line 267
    .line 268
    .line 269
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isHidden()Z

    .line 270
    .line 271
    .line 272
    move-result v1

    .line 273
    if-nez v1, :cond_e

    .line 274
    .line 275
    invoke-virtual {p0, p3, p2}, Lcom/apple/android/music/common/fragment/NavHostContainerFragment;->f1(LO4/J;LO4/H;)LM9/d;

    .line 276
    .line 277
    .line 278
    move-result-object p2

    .line 279
    iput-object p2, p0, Lcom/apple/android/music/common/fragment/NavHostContainerFragment;->a:LM9/d;

    .line 280
    .line 281
    :cond_e
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 282
    .line 283
    .line 284
    move-result-object p2

    .line 285
    if-eqz p2, :cond_10

    .line 286
    .line 287
    new-instance v1, Lcom/apple/android/music/common/fragment/NavHostContainerFragment$b;

    .line 288
    .line 289
    invoke-direct {v1, p0, p3}, Lcom/apple/android/music/common/fragment/NavHostContainerFragment$b;-><init>(Lcom/apple/android/music/common/fragment/NavHostContainerFragment;LO4/J;)V

    .line 290
    .line 291
    .line 292
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 293
    .line 294
    .line 295
    move-result-object p0

    .line 296
    const-string p3, "getViewLifecycleOwner(...)"

    .line 297
    .line 298
    invoke-static {p0, p3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 299
    .line 300
    .line 301
    iget-object p2, p2, Le/i;->c:Lx2/j;

    .line 302
    .line 303
    iget-object p3, p2, Lx2/j;->b:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 304
    .line 305
    invoke-virtual {p3, v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    .line 306
    .line 307
    .line 308
    iget-object p3, p2, Lx2/j;->a:Ljava/lang/Runnable;

    .line 309
    .line 310
    invoke-interface {p3}, Ljava/lang/Runnable;->run()V

    .line 311
    .line 312
    .line 313
    invoke-interface {p0}, Landroidx/lifecycle/C;->getLifecycle()Landroidx/lifecycle/u;

    .line 314
    .line 315
    .line 316
    move-result-object p0

    .line 317
    iget-object p3, p2, Lx2/j;->c:Ljava/util/HashMap;

    .line 318
    .line 319
    invoke-virtual {p3, v1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 320
    .line 321
    .line 322
    move-result-object v2

    .line 323
    check-cast v2, Lx2/j$a;

    .line 324
    .line 325
    if-eqz v2, :cond_f

    .line 326
    .line 327
    iget-object v3, v2, Lx2/j$a;->a:Landroidx/lifecycle/u;

    .line 328
    .line 329
    iget-object v4, v2, Lx2/j$a;->b:Lx2/i;

    .line 330
    .line 331
    invoke-virtual {v3, v4}, Landroidx/lifecycle/u;->d(Landroidx/lifecycle/B;)V

    .line 332
    .line 333
    .line 334
    iput-object v0, v2, Lx2/j$a;->b:Lx2/i;

    .line 335
    .line 336
    :cond_f
    new-instance v0, Lx2/i;

    .line 337
    .line 338
    invoke-direct {v0, p2, v1}, Lx2/i;-><init>(Lx2/j;Lcom/apple/android/music/common/fragment/NavHostContainerFragment$b;)V

    .line 339
    .line 340
    .line 341
    new-instance p2, Lx2/j$a;

    .line 342
    .line 343
    invoke-direct {p2, p0, v0}, Lx2/j$a;-><init>(Landroidx/lifecycle/u;Lx2/i;)V

    .line 344
    .line 345
    .line 346
    invoke-virtual {p3, v1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 347
    .line 348
    .line 349
    :cond_10
    iget-object p0, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 350
    .line 351
    const-string p1, "getRoot(...)"

    .line 352
    .line 353
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 354
    .line 355
    .line 356
    return-object p0

    .line 357
    :cond_11
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 358
    .line 359
    iget-object p0, p0, Lcom/apple/android/music/common/fragment/NavHostContainerFragment;->b:Lcom/apple/android/music/common/z;

    .line 360
    .line 361
    new-instance p2, Ljava/lang/StringBuilder;

    .line 362
    .line 363
    const-string p3, "BottomTab: "

    .line 364
    .line 365
    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 366
    .line 367
    .line 368
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 369
    .line 370
    .line 371
    const-string p0, "   Unable to inflate nav graph. Something is very wrong!"

    .line 372
    .line 373
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 374
    .line 375
    .line 376
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 377
    .line 378
    .line 379
    move-result-object p0

    .line 380
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 381
    .line 382
    .line 383
    throw p1
.end method

.method public final onDestroyView()V
    .locals 3

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/o;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/common/fragment/NavHostContainerFragment;->a:LM9/d;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/fragment/NavHostContainerFragment;->e1(LM9/d;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move-object v0, v1

    .line 19
    :goto_0
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 20
    .line 21
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    iput-object v1, p0, Lcom/apple/android/music/common/fragment/NavHostContainerFragment;->a:LM9/d;

    .line 28
    .line 29
    :cond_1
    return-void
.end method

.method public final onHiddenChanged(Z)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onHiddenChanged(Z)V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    if-eqz p1, :cond_1

    .line 6
    .line 7
    iget-object p1, p0, Lcom/apple/android/music/common/fragment/NavHostContainerFragment;->a:LM9/d;

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/fragment/NavHostContainerFragment;->e1(LM9/d;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move-object p1, v0

    .line 21
    :goto_0
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 22
    .line 23
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-eqz p1, :cond_5

    .line 28
    .line 29
    iput-object v0, p0, Lcom/apple/android/music/common/fragment/NavHostContainerFragment;->a:LM9/d;

    .line 30
    .line 31
    return-void

    .line 32
    :cond_1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    const v1, 0x7f0a0834

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1, v1}, Landroidx/fragment/app/G;->D(I)Landroidx/fragment/app/o;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    instance-of v1, p1, Landroidx/navigation/fragment/NavHostFragment;

    .line 44
    .line 45
    if-eqz v1, :cond_2

    .line 46
    .line 47
    check-cast p1, Landroidx/navigation/fragment/NavHostFragment;

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_2
    move-object p1, v0

    .line 51
    :goto_1
    if-eqz p1, :cond_3

    .line 52
    .line 53
    invoke-virtual {p1}, Landroidx/navigation/fragment/NavHostFragment;->d1()LO4/J;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    goto :goto_2

    .line 58
    :cond_3
    move-object p1, v0

    .line 59
    :goto_2
    if-eqz p1, :cond_4

    .line 60
    .line 61
    iget-object v0, p1, LO4/w;->b:LR4/m;

    .line 62
    .line 63
    invoke-virtual {v0}, LR4/m;->g()LO4/H;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    :cond_4
    if-eqz v0, :cond_5

    .line 68
    .line 69
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/music/common/fragment/NavHostContainerFragment;->f1(LO4/J;LO4/H;)LM9/d;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    iput-object v0, p0, Lcom/apple/android/music/common/fragment/NavHostContainerFragment;->a:LM9/d;

    .line 74
    .line 75
    const/4 v0, 0x1

    .line 76
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/music/common/fragment/NavHostContainerFragment;->d1(LO4/J;Z)V

    .line 77
    .line 78
    .line 79
    :cond_5
    return-void
.end method
