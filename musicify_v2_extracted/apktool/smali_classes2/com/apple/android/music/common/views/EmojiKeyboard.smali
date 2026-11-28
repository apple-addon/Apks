.class public final Lcom/apple/android/music/common/views/EmojiKeyboard;
.super Lcom/google/android/material/bottomsheet/c;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Lcom/apple/android/music/common/views/EmojiKeyboard;",
        "Lcom/google/android/material/bottomsheet/c;",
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

.field public b:Lcom/apple/android/music/player/viewmodel/EmojiBar;

.field public c:Lcom/apple/android/music/player/fragment/A0;


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, Lcom/google/android/material/bottomsheet/c;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LO4/B;

    .line 5
    .line 6
    const/4 v1, 0x7

    .line 7
    invoke-direct {v0, p0, v1}, LO4/B;-><init>(Ljava/lang/Object;I)V

    .line 8
    .line 9
    .line 10
    sget-object v1, Lai/m;->NONE:Lai/m;

    .line 11
    .line 12
    new-instance v2, Lcom/apple/android/music/common/views/EmojiKeyboard$b;

    .line 13
    .line 14
    invoke-direct {v2, v0}, Lcom/apple/android/music/common/views/EmojiKeyboard$b;-><init>(LO4/B;)V

    .line 15
    .line 16
    .line 17
    invoke-static {v1, v2}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sget-object v1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 22
    .line 23
    const-class v2, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;

    .line 24
    .line 25
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    new-instance v2, Lcom/apple/android/music/common/views/EmojiKeyboard$c;

    .line 30
    .line 31
    invoke-direct {v2, v0}, Lcom/apple/android/music/common/views/EmojiKeyboard$c;-><init>(Lai/k;)V

    .line 32
    .line 33
    .line 34
    new-instance v3, Lcom/apple/android/music/common/views/EmojiKeyboard$d;

    .line 35
    .line 36
    invoke-direct {v3, v0}, Lcom/apple/android/music/common/views/EmojiKeyboard$d;-><init>(Lai/k;)V

    .line 37
    .line 38
    .line 39
    new-instance v4, Lcom/apple/android/music/common/views/EmojiKeyboard$e;

    .line 40
    .line 41
    invoke-direct {v4, p0, v0}, Lcom/apple/android/music/common/views/EmojiKeyboard$e;-><init>(Lcom/apple/android/music/common/views/EmojiKeyboard;Lai/k;)V

    .line 42
    .line 43
    .line 44
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    iput-object v0, p0, Lcom/apple/android/music/common/views/EmojiKeyboard;->a:Landroidx/lifecycle/d0;

    .line 49
    .line 50
    return-void
.end method


# virtual methods
.method public final d1()Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/views/EmojiKeyboard;->a:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;

    .line 8
    .line 9
    return-object p0
.end method

.method public final e1(Lq8/u3;)V
    .locals 3

    .line 1
    new-instance v0, Lcom/apple/android/music/common/views/EmojiSearchFragment;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/common/views/EmojiSearchFragment;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    const-string v2, "emojiSearch"

    .line 11
    .line 12
    invoke-virtual {v0, v1, v2}, Landroidx/fragment/app/DialogFragment;->show(Landroidx/fragment/app/G;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/apple/android/music/common/views/EmojiKeyboard;->b:Lcom/apple/android/music/player/viewmodel/EmojiBar;

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    const-string v0, "null cannot be cast to non-null type android.view.ViewGroup"

    .line 20
    .line 21
    iget-object p1, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 22
    .line 23
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    check-cast p1, Landroid/view/ViewGroup;

    .line 27
    .line 28
    iget-object p0, p0, Lcom/apple/android/music/common/views/EmojiKeyboard;->b:Lcom/apple/android/music/player/viewmodel/EmojiBar;

    .line 29
    .line 30
    invoke-virtual {p1, p0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 31
    .line 32
    .line 33
    :cond_0
    return-void
.end method

.method public final getTheme()I
    .locals 0

    .line 1
    const p0, 0x7f150171

    .line 2
    .line 3
    .line 4
    return p0
.end method

.method public final onCancel(Landroid/content/DialogInterface;)V
    .locals 1

    .line 1
    const-string v0, "dialog"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Landroidx/fragment/app/DialogFragment;->onCancel(Landroid/content/DialogInterface;)V

    .line 7
    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/music/common/views/EmojiKeyboard;->c:Lcom/apple/android/music/player/fragment/A0;

    .line 10
    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/fragment/A0;->onCancel(Landroid/content/DialogInterface;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final onCreateDialog(Landroid/os/Bundle;)Landroid/app/Dialog;
    .locals 2

    .line 1
    new-instance p1, Lcom/apple/android/music/common/actionsheet/v;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    const v0, 0x7f150171

    .line 11
    .line 12
    .line 13
    invoke-direct {p1, p0, v0}, Lcom/apple/android/music/common/actionsheet/v;-><init>(Landroid/content/Context;I)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    if-eqz p0, :cond_0

    .line 21
    .line 22
    invoke-virtual {p0}, Landroid/view/Window;->getContext()Landroid/content/Context;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    const v1, 0x7f060032

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v1}, Landroid/content/Context;->getColor(I)I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    invoke-virtual {p0, v0}, Landroid/view/Window;->setNavigationBarColor(I)V

    .line 34
    .line 35
    .line 36
    :cond_0
    return-object p1
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 6

    .line 1
    const/4 p3, 0x0

    .line 2
    const/4 v0, 0x1

    .line 3
    const-string v1, "inflater"

    .line 4
    .line 5
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/common/views/EmojiKeyboard;->d1()Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1}, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;->getEmojiCategories()V

    .line 13
    .line 14
    .line 15
    sget v1, Lq8/u3;->b0:I

    .line 16
    .line 17
    sget-object v1, Landroidx/databinding/g;->b:Lq8/W2;

    .line 18
    .line 19
    const v2, 0x7f0d0210

    .line 20
    .line 21
    .line 22
    invoke-static {p1, v2, p2, v0, v1}, Landroidx/databinding/ViewDataBinding;->w(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLjava/lang/Object;)Landroidx/databinding/ViewDataBinding;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    check-cast p1, Lq8/u3;

    .line 27
    .line 28
    const-string p2, "inflate(...)"

    .line 29
    .line 30
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    iget-object p2, p1, Lq8/u3;->a0:Landroidx/viewpager2/widget/ViewPager2;

    .line 34
    .line 35
    const-string v1, "viewpager"

    .line 36
    .line 37
    invoke-static {p2, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    iget-object v1, p1, Lq8/u3;->Z:Lcom/google/android/material/tabs/TabLayout;

    .line 41
    .line 42
    const-string v2, "tabLayout"

    .line 43
    .line 44
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    new-instance v2, Lcom/apple/android/music/common/views/a0;

    .line 48
    .line 49
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    const-string v4, "getChildFragmentManager(...)"

    .line 54
    .line 55
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getLifecycle()Landroidx/lifecycle/u;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    const-string v5, "<get-lifecycle>(...)"

    .line 63
    .line 64
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p0}, Lcom/apple/android/music/common/views/EmojiKeyboard;->d1()Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;

    .line 68
    .line 69
    .line 70
    move-result-object v5

    .line 71
    invoke-direct {v2, v3, v4, v5}, Lcom/apple/android/music/common/views/a0;-><init>(Landroidx/fragment/app/G;Landroidx/lifecycle/u;Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p2, v2}, Landroidx/viewpager2/widget/ViewPager2;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$f;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p2, v0, p3}, Landroidx/viewpager2/widget/ViewPager2;->d(IZ)V

    .line 78
    .line 79
    .line 80
    new-instance v2, Lcom/google/android/material/tabs/c;

    .line 81
    .line 82
    new-instance v3, LA6/g;

    .line 83
    .line 84
    const/4 v4, 0x5

    .line 85
    invoke-direct {v3, p0, v4}, LA6/g;-><init>(Ljava/lang/Object;I)V

    .line 86
    .line 87
    .line 88
    invoke-direct {v2, v1, p2, v0, v3}, Lcom/google/android/material/tabs/c;-><init>(Lcom/google/android/material/tabs/TabLayout;Landroidx/viewpager2/widget/ViewPager2;ZLcom/google/android/material/tabs/c$b;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p0}, Lcom/apple/android/music/common/views/EmojiKeyboard;->d1()Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;

    .line 92
    .line 93
    .line 94
    move-result-object p2

    .line 95
    invoke-virtual {p2}, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;->getEmojiMainCategoriesLiveData()Landroidx/lifecycle/H;

    .line 96
    .line 97
    .line 98
    move-result-object p2

    .line 99
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    new-instance v3, Lb9/m;

    .line 104
    .line 105
    invoke-direct {v3, v2, v0}, Lb9/m;-><init>(Ljava/lang/Object;I)V

    .line 106
    .line 107
    .line 108
    new-instance v2, Lcom/apple/android/music/common/views/EmojiKeyboard$sam$androidx_lifecycle_Observer$0;

    .line 109
    .line 110
    invoke-direct {v2, v3}, Lcom/apple/android/music/common/views/EmojiKeyboard$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {p2, v1, v2}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 114
    .line 115
    .line 116
    iget-object p2, p1, Lq8/u3;->Y:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 117
    .line 118
    const v1, 0x7f0a098a

    .line 119
    .line 120
    .line 121
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    check-cast v1, Landroid/widget/EditText;

    .line 126
    .line 127
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 128
    .line 129
    .line 130
    move-result-object v2

    .line 131
    const v3, 0x7f06010f

    .line 132
    .line 133
    .line 134
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getColor(I)I

    .line 135
    .line 136
    .line 137
    move-result v2

    .line 138
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 142
    .line 143
    .line 144
    move-result-object v2

    .line 145
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getColor(I)I

    .line 146
    .line 147
    .line 148
    move-result v2

    .line 149
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setHintTextColor(I)V

    .line 150
    .line 151
    .line 152
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/fragment/K1;

    .line 153
    .line 154
    invoke-direct {v1, p0, v0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/K1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {p2, v1}, Lcom/apple/android/music/common/views/CustomSearchView;->setEditTextFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 158
    .line 159
    .line 160
    new-instance v0, Lcom/apple/android/music/common/views/S;

    .line 161
    .line 162
    invoke-direct {v0, p0, p3, p1}, Lcom/apple/android/music/common/views/S;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {p2, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 166
    .line 167
    .line 168
    invoke-virtual {p0}, Lcom/apple/android/music/common/views/EmojiKeyboard;->d1()Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;

    .line 169
    .line 170
    .line 171
    move-result-object p2

    .line 172
    invoke-virtual {p2}, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;->getOnEmojiKeySelectedLiveData()Landroidx/lifecycle/H;

    .line 173
    .line 174
    .line 175
    move-result-object p2

    .line 176
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 177
    .line 178
    .line 179
    move-result-object p3

    .line 180
    new-instance v0, LF7/r;

    .line 181
    .line 182
    const/4 v1, 0x7

    .line 183
    invoke-direct {v0, p0, v1}, LF7/r;-><init>(Ljava/lang/Object;I)V

    .line 184
    .line 185
    .line 186
    new-instance v1, Lcom/apple/android/music/common/views/EmojiKeyboard$sam$androidx_lifecycle_Observer$0;

    .line 187
    .line 188
    invoke-direct {v1, v0}, Lcom/apple/android/music/common/views/EmojiKeyboard$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 189
    .line 190
    .line 191
    invoke-virtual {p2, p3, v1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 192
    .line 193
    .line 194
    invoke-virtual {p0}, Lcom/apple/android/music/common/views/EmojiKeyboard;->d1()Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;

    .line 195
    .line 196
    .line 197
    move-result-object p2

    .line 198
    invoke-virtual {p2}, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;->getOnEmojiLongPressedLiveData()Landroidx/lifecycle/H;

    .line 199
    .line 200
    .line 201
    move-result-object p2

    .line 202
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 203
    .line 204
    .line 205
    move-result-object p3

    .line 206
    new-instance v0, Lcom/apple/android/music/common/views/T;

    .line 207
    .line 208
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/common/views/T;-><init>(Lcom/apple/android/music/common/views/EmojiKeyboard;Lq8/u3;)V

    .line 209
    .line 210
    .line 211
    new-instance p0, Lcom/apple/android/music/common/views/EmojiKeyboard$sam$androidx_lifecycle_Observer$0;

    .line 212
    .line 213
    invoke-direct {p0, v0}, Lcom/apple/android/music/common/views/EmojiKeyboard$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 214
    .line 215
    .line 216
    invoke-virtual {p2, p3, p0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 217
    .line 218
    .line 219
    iget-object p0, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 220
    .line 221
    const-string p1, "getRoot(...)"

    .line 222
    .line 223
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 224
    .line 225
    .line 226
    return-object p0
.end method

.method public final onResume()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/DialogFragment;->getDialog()Landroid/app/Dialog;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    iget v1, v1, Landroid/view/WindowManager$LayoutParams;->width:I

    .line 20
    .line 21
    invoke-static {}, Lcom/apple/android/music/utils/f1;->g()Landroid/util/DisplayMetrics;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    iget v2, v2, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 26
    .line 27
    mul-int/lit8 v2, v2, 0x2

    .line 28
    .line 29
    div-int/lit8 v2, v2, 0x5

    .line 30
    .line 31
    invoke-virtual {v0, v1, v2}, Landroid/view/Window;->setLayout(II)V

    .line 32
    .line 33
    .line 34
    const/16 v1, 0x50

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Landroid/view/Window;->setGravity(I)V

    .line 37
    .line 38
    .line 39
    invoke-super {p0}, Landroidx/fragment/app/o;->onResume()V

    .line 40
    .line 41
    .line 42
    return-void
.end method
