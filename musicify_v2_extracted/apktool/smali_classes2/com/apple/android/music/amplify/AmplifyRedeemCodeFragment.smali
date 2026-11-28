.class public final Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;
.super Lcom/apple/android/music/common/BaseActivityFragment;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;",
        "Lcom/apple/android/music/common/BaseActivityFragment;",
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


# static fields
.field public static final synthetic k:I


# instance fields
.field public a:Lq8/l4;

.field public b:Landroid/widget/ImageView;

.field public c:Lcom/apple/android/music/common/views/CustomTextButton;

.field public d:Lcom/apple/android/music/common/views/CustomEditText;

.field public e:Lcom/apple/android/music/common/views/Loader;

.field public f:Landroid/widget/ImageView;

.field public g:Lcom/apple/android/music/common/views/CustomTextButton;

.field public final h:Landroidx/lifecycle/d0;

.field public j:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/BaseActivityFragment;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment$b;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment$b;-><init>(Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;)V

    .line 7
    .line 8
    .line 9
    sget-object v1, Lai/m;->NONE:Lai/m;

    .line 10
    .line 11
    new-instance v2, Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment$c;

    .line 12
    .line 13
    invoke-direct {v2, v0}, Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment$c;-><init>(Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment$b;)V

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
    new-instance v2, Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment$d;

    .line 29
    .line 30
    invoke-direct {v2, v0}, Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment$d;-><init>(Lai/k;)V

    .line 31
    .line 32
    .line 33
    new-instance v3, Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment$e;

    .line 34
    .line 35
    invoke-direct {v3, v0}, Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment$e;-><init>(Lai/k;)V

    .line 36
    .line 37
    .line 38
    new-instance v4, Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment$f;

    .line 39
    .line 40
    invoke-direct {v4, p0, v0}, Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment$f;-><init>(Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;Lai/k;)V

    .line 41
    .line 42
    .line 43
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iput-object v0, p0, Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;->h:Landroidx/lifecycle/d0;

    .line 48
    .line 49
    return-void
.end method


# virtual methods
.method public final getLoader()Lcom/apple/android/music/common/views/Loader;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;->e:Lcom/apple/android/music/common/views/Loader;

    .line 2
    .line 3
    return-object p0
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 3

    .line 1
    const-string v0, "inflater"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2, p3}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    sget-object p3, Landroidx/databinding/g;->b:Lq8/W2;

    .line 10
    .line 11
    const v0, 0x7f0d0238

    .line 12
    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-static {p1, v0, p2, v1, p3}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Lq8/l4;

    .line 20
    .line 21
    iput-object p1, p0, Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;->a:Lq8/l4;

    .line 22
    .line 23
    const/4 p2, 0x0

    .line 24
    const-string p3, "mBinding"

    .line 25
    .line 26
    if-eqz p1, :cond_8

    .line 27
    .line 28
    iget-object v0, p1, Lq8/l4;->a0:Lq8/f4;

    .line 29
    .line 30
    iget-object v0, v0, Lq8/f4;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 31
    .line 32
    iget-object v1, p1, Lq8/l4;->Y:Lq8/h4;

    .line 33
    .line 34
    iget-object v2, v1, Lq8/h4;->X:Landroid/widget/ImageView;

    .line 35
    .line 36
    iput-object v2, p0, Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;->b:Landroid/widget/ImageView;

    .line 37
    .line 38
    iget-object v2, v1, Lq8/h4;->Z:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 39
    .line 40
    iput-object v2, p0, Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;->c:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 41
    .line 42
    iget-object v1, v1, Lq8/h4;->a0:Lcom/apple/android/music/common/views/CustomEditText;

    .line 43
    .line 44
    iput-object v1, p0, Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;->d:Lcom/apple/android/music/common/views/CustomEditText;

    .line 45
    .line 46
    iget-object v1, p1, Lq8/l4;->X:Lcom/apple/android/music/common/views/Loader;

    .line 47
    .line 48
    iput-object v1, p0, Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;->e:Lcom/apple/android/music/common/views/Loader;

    .line 49
    .line 50
    iget-object p1, p1, Lq8/l4;->Z:Lq8/j4;

    .line 51
    .line 52
    iget-object v1, p1, Lq8/j4;->Z:Landroid/widget/ImageView;

    .line 53
    .line 54
    iput-object v1, p0, Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;->f:Landroid/widget/ImageView;

    .line 55
    .line 56
    iget-object p1, p1, Lq8/j4;->a0:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 57
    .line 58
    iput-object p1, p0, Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;->g:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 59
    .line 60
    if-eqz v0, :cond_0

    .line 61
    .line 62
    new-instance p1, La7/e;

    .line 63
    .line 64
    invoke-direct {p1, p0}, La7/e;-><init>(Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v0, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 68
    .line 69
    .line 70
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;->b:Landroid/widget/ImageView;

    .line 71
    .line 72
    if-eqz p1, :cond_1

    .line 73
    .line 74
    new-instance v0, La7/f;

    .line 75
    .line 76
    const/4 v1, 0x0

    .line 77
    invoke-direct {v0, p0, v1}, La7/f;-><init>(Landroidx/fragment/app/o;I)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 81
    .line 82
    .line 83
    :cond_1
    iget-object p1, p0, Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;->f:Landroid/widget/ImageView;

    .line 84
    .line 85
    if-eqz p1, :cond_2

    .line 86
    .line 87
    new-instance v0, La7/g;

    .line 88
    .line 89
    const/4 v1, 0x0

    .line 90
    invoke-direct {v0, p0, v1}, La7/g;-><init>(Landroidx/fragment/app/o;I)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 94
    .line 95
    .line 96
    :cond_2
    iget-object p1, p0, Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;->g:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 97
    .line 98
    if-eqz p1, :cond_3

    .line 99
    .line 100
    new-instance v0, La7/h;

    .line 101
    .line 102
    const/4 v1, 0x0

    .line 103
    invoke-direct {v0, p0, v1}, La7/h;-><init>(Landroidx/fragment/app/o;I)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 107
    .line 108
    .line 109
    :cond_3
    iget-object p1, p0, Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;->c:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 110
    .line 111
    if-eqz p1, :cond_4

    .line 112
    .line 113
    new-instance v0, La7/i;

    .line 114
    .line 115
    const/4 v1, 0x0

    .line 116
    invoke-direct {v0, p0, v1}, La7/i;-><init>(Landroidx/fragment/app/o;I)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 120
    .line 121
    .line 122
    :cond_4
    iget-object p1, p0, Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;->d:Lcom/apple/android/music/common/views/CustomEditText;

    .line 123
    .line 124
    if-eqz p1, :cond_5

    .line 125
    .line 126
    new-instance v0, La7/k;

    .line 127
    .line 128
    invoke-direct {v0, p0}, La7/k;-><init>(Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setOnEditorActionListener(Landroid/widget/TextView$OnEditorActionListener;)V

    .line 132
    .line 133
    .line 134
    :cond_5
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    if-eqz p1, :cond_6

    .line 139
    .line 140
    const-string v0, "intent_fragment_redeem_code"

    .line 141
    .line 142
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    goto :goto_0

    .line 147
    :cond_6
    move-object p1, p2

    .line 148
    :goto_0
    iput-object p1, p0, Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;->j:Ljava/lang/String;

    .line 149
    .line 150
    iget-object p0, p0, Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;->a:Lq8/l4;

    .line 151
    .line 152
    if-eqz p0, :cond_7

    .line 153
    .line 154
    iget-object p0, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 155
    .line 156
    const-string p1, "getRoot(...)"

    .line 157
    .line 158
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 159
    .line 160
    .line 161
    return-object p0

    .line 162
    :cond_7
    invoke-static {p3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    throw p2

    .line 166
    :cond_8
    invoke-static {p3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    throw p2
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
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/common/BaseActivityFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;->a:Lq8/l4;

    .line 10
    .line 11
    if-eqz p1, :cond_6

    .line 12
    .line 13
    iget-object p2, p0, Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;->j:Ljava/lang/String;

    .line 14
    .line 15
    if-eqz p2, :cond_1

    .line 16
    .line 17
    invoke-static {p2}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    if-eqz p2, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 p2, 0x0

    .line 25
    goto :goto_1

    .line 26
    :cond_1
    :goto_0
    const/4 p2, 0x1

    .line 27
    :goto_1
    invoke-virtual {p1, p2}, Lq8/l4;->p0(Z)V

    .line 28
    .line 29
    .line 30
    iget-object p1, p0, Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;->j:Ljava/lang/String;

    .line 31
    .line 32
    if-eqz p1, :cond_2

    .line 33
    .line 34
    invoke-static {p1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    :cond_2
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getView()Landroid/view/View;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    if-eqz p1, :cond_3

    .line 43
    .line 44
    new-instance p2, La7/d;

    .line 45
    .line 46
    invoke-direct {p2, p0}, La7/d;-><init>(Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 50
    .line 51
    .line 52
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;->r1()Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-virtual {p1}, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->getLoadingLiveData()Landroidx/lifecycle/H;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    new-instance v0, LX8/u;

    .line 65
    .line 66
    const/4 v1, 0x1

    .line 67
    invoke-direct {v0, p0, v1}, LX8/u;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;I)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p1, p2, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0}, Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;->r1()Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    invoke-virtual {p1}, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->getResponseLiveData()Landroidx/lifecycle/H;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 82
    .line 83
    .line 84
    move-result-object p2

    .line 85
    new-instance v0, LX8/v;

    .line 86
    .line 87
    invoke-direct {v0, p0, v1}, LX8/v;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;I)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {p1, p2, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 91
    .line 92
    .line 93
    iget-object p1, p0, Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;->j:Ljava/lang/String;

    .line 94
    .line 95
    if-eqz p1, :cond_5

    .line 96
    .line 97
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 98
    .line 99
    .line 100
    move-result-object p2

    .line 101
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 106
    .line 107
    .line 108
    invoke-static {v0}, Lgc/d;->f(Landroid/content/Context;)Z

    .line 109
    .line 110
    .line 111
    move-result p2

    .line 112
    if-nez p2, :cond_4

    .line 113
    .line 114
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 119
    .line 120
    .line 121
    move-result-object p2

    .line 122
    new-instance v0, Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment$a;

    .line 123
    .line 124
    invoke-direct {v0, p0}, Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment$a;-><init>(Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 128
    .line 129
    .line 130
    const/4 p0, -0x1

    .line 131
    invoke-static {p2, p0, v0}, Lgc/d;->j(Landroid/content/Context;ILcom/apple/android/music/amplify/AmplifyRedeemCodeFragment$a;)V

    .line 132
    .line 133
    .line 134
    return-void

    .line 135
    :cond_4
    invoke-virtual {p0, p1}, Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;->s1(Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    :cond_5
    return-void

    .line 139
    :cond_6
    const-string p0, "mBinding"

    .line 140
    .line 141
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    const/4 p0, 0x0

    .line 145
    throw p0
.end method

.method public final r1()Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;->h:Landroidx/lifecycle/d0;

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

.method public final s1(Ljava/lang/String;)V
    .locals 9

    .line 1
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->canLoadContent()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;->t1()V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    if-eqz v0, :cond_1

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;->r1()Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {p0, p1}, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->redeemCode(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_1
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {v0}, Llb/b;->d()Lcom/apple/android/music/storeapi/stores/ConfigurationStore;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    const-string v2, "getViewLifecycleOwner(...)"

    .line 40
    .line 41
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-static {v0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    new-instance v3, La7/j;

    .line 49
    .line 50
    const/4 v0, 0x0

    .line 51
    invoke-direct {v3, p0, v0, p1}, La7/j;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    new-instance v4, La7/b;

    .line 55
    .line 56
    const/4 p1, 0x0

    .line 57
    invoke-direct {v4, p0, p1}, La7/b;-><init>(Ljava/lang/Object;I)V

    .line 58
    .line 59
    .line 60
    const/4 v8, 0x0

    .line 61
    const-wide/16 v5, 0x0

    .line 62
    .line 63
    const/16 v7, 0x8

    .line 64
    .line 65
    invoke-static/range {v1 .. v8}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore;->awaitBagConfigWithTimeout$default(Lcom/apple/android/music/storeapi/stores/ConfigurationStore;LNj/G;Loi/l;Loi/p;JILjava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    return-void
.end method

.method public final t1()V
    .locals 5

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 5
    .line 6
    .line 7
    new-instance v1, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 8
    .line 9
    const v2, 0x7f1407a7

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, v2}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    new-instance v3, La7/c;

    .line 17
    .line 18
    const/4 v4, 0x0

    .line 19
    invoke-direct {v3, p0, v4}, La7/c;-><init>(Ljava/lang/Object;I)V

    .line 20
    .line 21
    .line 22
    invoke-direct {v1, v2, v3}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 23
    .line 24
    .line 25
    invoke-static {v0, v1}, LI6/P;->d(Ljava/util/ArrayList;Lcom/apple/android/music/commerce/fragments/b$d;)Lcom/apple/android/music/commerce/fragments/b$c;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    const v2, 0x7f140783

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v2}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    iput-object v2, v1, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 37
    .line 38
    const v2, 0x7f140781

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0, v2}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    iput-object v2, v1, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 46
    .line 47
    iput-object v0, v1, Lcom/apple/android/music/commerce/fragments/b$c;->c:Ljava/util/ArrayList;

    .line 48
    .line 49
    invoke-virtual {p0, v1}, Lcom/apple/android/music/common/BaseActivityFragment;->showCommonDialog(Lcom/apple/android/music/commerce/fragments/b$c;)V

    .line 50
    .line 51
    .line 52
    return-void
.end method
