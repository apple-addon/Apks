.class public final Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;
.super Landroidx/fragment/app/DialogFragment;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;",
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
.field public a:Landroid/widget/ImageView;

.field public b:Lcom/apple/android/music/common/views/CustomTextButton;

.field public c:Landroid/widget/FrameLayout;

.field public d:Lcom/apple/android/music/common/views/CustomEditText;

.field public final e:Landroidx/lifecycle/d0;


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/DialogFragment;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog$e;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog$e;-><init>(Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;)V

    .line 7
    .line 8
    .line 9
    sget-object v1, Lai/m;->NONE:Lai/m;

    .line 10
    .line 11
    new-instance v2, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog$f;

    .line 12
    .line 13
    invoke-direct {v2, v0}, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog$f;-><init>(Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog$e;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v1, v2}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    sget-object v1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 21
    .line 22
    const-class v2, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    new-instance v2, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog$g;

    .line 29
    .line 30
    invoke-direct {v2, v0}, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog$g;-><init>(Lai/k;)V

    .line 31
    .line 32
    .line 33
    new-instance v3, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog$h;

    .line 34
    .line 35
    invoke-direct {v3, v0}, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog$h;-><init>(Lai/k;)V

    .line 36
    .line 37
    .line 38
    new-instance v4, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog$i;

    .line 39
    .line 40
    invoke-direct {v4, p0, v0}, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog$i;-><init>(Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;Lai/k;)V

    .line 41
    .line 42
    .line 43
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iput-object v0, p0, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;->e:Landroidx/lifecycle/d0;

    .line 48
    .line 49
    return-void
.end method


# virtual methods
.method public final d1()Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;->e:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;

    .line 8
    .line 9
    return-object p0
.end method

.method public final e1(Z)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;->c:Landroid/widget/FrameLayout;

    .line 4
    .line 5
    if-eqz p0, :cond_1

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;->c:Landroid/widget/FrameLayout;

    .line 13
    .line 14
    if-eqz p0, :cond_1

    .line 15
    .line 16
    const/16 p1, 0x8

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 19
    .line 20
    .line 21
    :cond_1
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/DialogFragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    const v0, 0x7f050015

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    const/4 v0, 0x0

    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    const p1, 0x7f1502cb

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v0, p1}, Landroidx/fragment/app/DialogFragment;->setStyle(II)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_0
    const p1, 0x7f150481

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0, v0, p1}, Landroidx/fragment/app/DialogFragment;->setStyle(II)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 2

    .line 1
    const-string p3, "inflater"

    .line 2
    .line 3
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroidx/fragment/app/DialogFragment;->getDialog()Landroid/app/Dialog;

    .line 7
    .line 8
    .line 9
    move-result-object p3

    .line 10
    const/4 v0, 0x0

    .line 11
    if-eqz p3, :cond_0

    .line 12
    .line 13
    invoke-virtual {p3, v0}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 14
    .line 15
    .line 16
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/DialogFragment;->getDialog()Landroid/app/Dialog;

    .line 17
    .line 18
    .line 19
    move-result-object p3

    .line 20
    if-eqz p3, :cond_1

    .line 21
    .line 22
    invoke-virtual {p3, v0}, Landroid/app/Dialog;->setCancelable(Z)V

    .line 23
    .line 24
    .line 25
    :cond_1
    sget-object p3, Landroidx/databinding/g;->b:Lq8/W2;

    .line 26
    .line 27
    const v1, 0x7f0d0268

    .line 28
    .line 29
    .line 30
    invoke-static {p1, v1, p2, v0, p3}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    const-string p2, "inflate(...)"

    .line 35
    .line 36
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    check-cast p1, Lq8/H5;

    .line 40
    .line 41
    iget-object p2, p1, Lq8/H5;->a0:Lcom/apple/android/music/common/views/CustomEditText;

    .line 42
    .line 43
    iput-object p2, p0, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;->d:Lcom/apple/android/music/common/views/CustomEditText;

    .line 44
    .line 45
    iget-object p2, p1, Lq8/H5;->c0:Landroid/widget/FrameLayout;

    .line 46
    .line 47
    iput-object p2, p0, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;->c:Landroid/widget/FrameLayout;

    .line 48
    .line 49
    iget-object p2, p1, Lq8/H5;->X:Landroid/widget/ImageView;

    .line 50
    .line 51
    iput-object p2, p0, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;->a:Landroid/widget/ImageView;

    .line 52
    .line 53
    iget-object p2, p1, Lq8/H5;->Z:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 54
    .line 55
    iput-object p2, p0, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;->b:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 56
    .line 57
    if-eqz p2, :cond_2

    .line 58
    .line 59
    invoke-virtual {p2, v0}, Landroid/view/View;->setEnabled(Z)V

    .line 60
    .line 61
    .line 62
    :cond_2
    iget-object p2, p0, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;->b:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 63
    .line 64
    if-eqz p2, :cond_3

    .line 65
    .line 66
    invoke-virtual {p2, v0}, Landroid/view/View;->setClickable(Z)V

    .line 67
    .line 68
    .line 69
    :cond_3
    iget-object p2, p0, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;->a:Landroid/widget/ImageView;

    .line 70
    .line 71
    if-eqz p2, :cond_4

    .line 72
    .line 73
    new-instance p3, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog$a;

    .line 74
    .line 75
    invoke-direct {p3, p0}, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog$a;-><init>(Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {p2, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 79
    .line 80
    .line 81
    :cond_4
    iget-object p2, p0, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;->b:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 82
    .line 83
    if-eqz p2, :cond_5

    .line 84
    .line 85
    new-instance p3, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog$b;

    .line 86
    .line 87
    invoke-direct {p3, p0}, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog$b;-><init>(Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {p2, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 91
    .line 92
    .line 93
    :cond_5
    iget-object p2, p0, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;->d:Lcom/apple/android/music/common/views/CustomEditText;

    .line 94
    .line 95
    if-eqz p2, :cond_6

    .line 96
    .line 97
    new-instance p3, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog$c;

    .line 98
    .line 99
    invoke-direct {p3, p0}, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog$c;-><init>(Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {p2, p3}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 103
    .line 104
    .line 105
    :cond_6
    iget-object p2, p0, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;->d:Lcom/apple/android/music/common/views/CustomEditText;

    .line 106
    .line 107
    if-eqz p2, :cond_7

    .line 108
    .line 109
    new-instance p3, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog$d;

    .line 110
    .line 111
    invoke-direct {p3, p0}, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog$d;-><init>(Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {p2, p3}, Landroid/widget/TextView;->setOnEditorActionListener(Landroid/widget/TextView$OnEditorActionListener;)V

    .line 115
    .line 116
    .line 117
    :cond_7
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 118
    .line 119
    .line 120
    move-result-object p2

    .line 121
    const/4 p3, 0x1

    .line 122
    if-eqz p2, :cond_c

    .line 123
    .line 124
    const-string v0, "intent_fragment_redeem_code"

    .line 125
    .line 126
    invoke-virtual {p2, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object p2

    .line 130
    if-eqz p2, :cond_c

    .line 131
    .line 132
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 133
    .line 134
    .line 135
    move-result v0

    .line 136
    if-nez v0, :cond_8

    .line 137
    .line 138
    goto :goto_0

    .line 139
    :cond_8
    iget-object v0, p0, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;->d:Lcom/apple/android/music/common/views/CustomEditText;

    .line 140
    .line 141
    if-eqz v0, :cond_9

    .line 142
    .line 143
    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 144
    .line 145
    .line 146
    :cond_9
    iget-object p2, p0, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;->b:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 147
    .line 148
    if-eqz p2, :cond_a

    .line 149
    .line 150
    invoke-virtual {p2, p3}, Landroid/view/View;->setEnabled(Z)V

    .line 151
    .line 152
    .line 153
    :cond_a
    iget-object p2, p0, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;->b:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 154
    .line 155
    if-eqz p2, :cond_b

    .line 156
    .line 157
    invoke-virtual {p2, p3}, Landroid/view/View;->setClickable(Z)V

    .line 158
    .line 159
    .line 160
    :cond_b
    invoke-static {}, LA/b;->g()Z

    .line 161
    .line 162
    .line 163
    move-result p2

    .line 164
    if-eqz p2, :cond_e

    .line 165
    .line 166
    iget-object p0, p0, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;->b:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 167
    .line 168
    if-eqz p0, :cond_e

    .line 169
    .line 170
    invoke-virtual {p0}, Landroid/view/View;->callOnClick()Z

    .line 171
    .line 172
    .line 173
    goto :goto_1

    .line 174
    :cond_c
    :goto_0
    iget-object p2, p0, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;->d:Lcom/apple/android/music/common/views/CustomEditText;

    .line 175
    .line 176
    if-eqz p2, :cond_d

    .line 177
    .line 178
    invoke-virtual {p2}, Landroid/view/View;->requestFocus()Z

    .line 179
    .line 180
    .line 181
    :cond_d
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 182
    .line 183
    .line 184
    move-result-object p0

    .line 185
    const-string p2, "input_method"

    .line 186
    .line 187
    invoke-virtual {p0, p2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    move-result-object p0

    .line 191
    const-string p2, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager"

    .line 192
    .line 193
    invoke-static {p0, p2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    check-cast p0, Landroid/view/inputmethod/InputMethodManager;

    .line 197
    .line 198
    const/4 p2, 0x2

    .line 199
    invoke-virtual {p0, p2, p3}, Landroid/view/inputmethod/InputMethodManager;->toggleSoftInput(II)V

    .line 200
    .line 201
    .line 202
    :cond_e
    :goto_1
    iget-object p0, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 203
    .line 204
    return-object p0
.end method

.method public final onDismiss(Landroid/content/DialogInterface;)V
    .locals 2

    .line 1
    const-string v0, "dialog"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/music/utils/StoreListener;->a:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 7
    .line 8
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "getViewLifecycleOwner(...)"

    .line 13
    .line 14
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-static {v0}, Lcom/apple/android/music/utils/StoreListener;->a(Landroidx/lifecycle/C;)V

    .line 18
    .line 19
    .line 20
    invoke-super {p0, p1}, Landroidx/fragment/app/DialogFragment;->onDismiss(Landroid/content/DialogInterface;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 2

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
    invoke-virtual {p0}, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;->d1()Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p1}, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->getLoadingLiveData()Landroidx/lifecycle/H;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    new-instance v0, Lcom/apple/android/music/common/actionsheet/lyrics/d;

    .line 22
    .line 23
    const/4 v1, 0x1

    .line 24
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/common/actionsheet/lyrics/d;-><init>(Landroidx/fragment/app/DialogFragment;I)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, p2, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;->d1()Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {p1}, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->getRedeemCodeSrvResponseLiveData()Landroidx/lifecycle/H;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    new-instance v0, LVb/A0;

    .line 43
    .line 44
    const/4 v1, 0x4

    .line 45
    invoke-direct {v0, p0, v1}, LVb/A0;-><init>(Ljava/lang/Object;I)V

    .line 46
    .line 47
    .line 48
    new-instance v1, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog$sam$androidx_lifecycle_Observer$0;

    .line 49
    .line 50
    invoke-direct {v1, v0}, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p1, p2, v1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 54
    .line 55
    .line 56
    sget-object p1, Lcom/apple/android/music/utils/StoreListener;->e:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 57
    .line 58
    if-eqz p1, :cond_0

    .line 59
    .line 60
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    new-instance v0, LR4/i;

    .line 65
    .line 66
    const/4 v1, 0x7

    .line 67
    invoke-direct {v0, p0, v1}, LR4/i;-><init>(Ljava/lang/Object;I)V

    .line 68
    .line 69
    .line 70
    new-instance v1, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog$sam$androidx_lifecycle_Observer$0;

    .line 71
    .line 72
    invoke-direct {v1, v0}, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {p1, p2, v1}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 76
    .line 77
    .line 78
    :cond_0
    sget-object p1, Lcom/apple/android/music/utils/StoreListener;->m:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 79
    .line 80
    if-eqz p1, :cond_1

    .line 81
    .line 82
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 83
    .line 84
    .line 85
    move-result-object p2

    .line 86
    new-instance v0, LL0/g;

    .line 87
    .line 88
    const/4 v1, 0x6

    .line 89
    invoke-direct {v0, p0, v1}, LL0/g;-><init>(Ljava/lang/Object;I)V

    .line 90
    .line 91
    .line 92
    new-instance v1, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog$sam$androidx_lifecycle_Observer$0;

    .line 93
    .line 94
    invoke-direct {v1, v0}, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p1, p2, v1}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 98
    .line 99
    .line 100
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;->d1()Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    invoke-virtual {p1}, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->getCodeDetailsResponseLiveData()Landroidx/lifecycle/H;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 109
    .line 110
    .line 111
    move-result-object p2

    .line 112
    new-instance v0, LR4/j;

    .line 113
    .line 114
    const/4 v1, 0x6

    .line 115
    invoke-direct {v0, p0, v1}, LR4/j;-><init>(Ljava/lang/Object;I)V

    .line 116
    .line 117
    .line 118
    new-instance v1, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog$sam$androidx_lifecycle_Observer$0;

    .line 119
    .line 120
    invoke-direct {v1, v0}, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {p1, p2, v1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 124
    .line 125
    .line 126
    sget-object p1, Lcom/apple/android/music/utils/StoreListener;->l:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 127
    .line 128
    if-eqz p1, :cond_2

    .line 129
    .line 130
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 131
    .line 132
    .line 133
    move-result-object p2

    .line 134
    new-instance v0, LCk/v;

    .line 135
    .line 136
    const/4 v1, 0x5

    .line 137
    invoke-direct {v0, p0, v1}, LCk/v;-><init>(Ljava/lang/Object;I)V

    .line 138
    .line 139
    .line 140
    new-instance v1, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog$sam$androidx_lifecycle_Observer$0;

    .line 141
    .line 142
    invoke-direct {v1, v0}, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 143
    .line 144
    .line 145
    invoke-virtual {p1, p2, v1}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 146
    .line 147
    .line 148
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;->d1()Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;

    .line 149
    .line 150
    .line 151
    move-result-object p1

    .line 152
    invoke-virtual {p1}, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->getRedeemCodeSrvErrorResponseLiveData()Landroidx/lifecycle/H;

    .line 153
    .line 154
    .line 155
    move-result-object p1

    .line 156
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 157
    .line 158
    .line 159
    move-result-object p2

    .line 160
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/m0;

    .line 161
    .line 162
    const/4 v1, 0x4

    .line 163
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/collection/mediaapi/fragment/m0;-><init>(Ljava/lang/Object;I)V

    .line 164
    .line 165
    .line 166
    new-instance p0, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog$sam$androidx_lifecycle_Observer$0;

    .line 167
    .line 168
    invoke-direct {p0, v0}, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 169
    .line 170
    .line 171
    invoke-virtual {p1, p2, p0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 172
    .line 173
    .line 174
    return-void
.end method
