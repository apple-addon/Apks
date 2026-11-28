.class public final Lcom/apple/android/music/collection/mediaapi/fragment/StartCollabUpsellFragment;
.super Lcom/apple/android/music/social/lightidentity/a;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Lcom/apple/android/music/collection/mediaapi/fragment/StartCollabUpsellFragment;",
        "Lcom/apple/android/music/social/lightidentity/a;",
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
.field public static final h:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 2
    .line 3
    const-class v1, Lcom/apple/android/music/collection/mediaapi/fragment/StartCollabUpsellFragment;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lvi/d;->i()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const-string v1, ".IS_ORIENTATION_CHANGE"

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    sput-object v0, Lcom/apple/android/music/collection/mediaapi/fragment/StartCollabUpsellFragment;->h:Ljava/lang/String;

    .line 23
    .line 24
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/social/lightidentity/a;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final onCreateDialog(Landroid/os/Bundle;)Landroid/app/Dialog;
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/DialogFragment;->onCreateDialog(Landroid/os/Bundle;)Landroid/app/Dialog;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-string v0, "onCreateDialog(...)"

    .line 6
    .line 7
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/j2;

    .line 11
    .line 12
    invoke-direct {v0, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/j2;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/StartCollabUpsellFragment;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroid/app/Dialog;->setOnKeyListener(Landroid/content/DialogInterface$OnKeyListener;)V

    .line 16
    .line 17
    .line 18
    return-object p1
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 4

    .line 1
    const-string v0, "inflater"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2, p3}, Lcom/apple/android/music/social/lightidentity/a;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0}, Lcom/apple/android/music/social/lightidentity/a;->f1()Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    instance-of v0, p2, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    check-cast p2, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 p2, 0x0

    .line 22
    :goto_0
    if-eqz p2, :cond_1

    .line 23
    .line 24
    invoke-virtual {p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->checkUsersAge()V

    .line 25
    .line 26
    .line 27
    :cond_1
    if-eqz p2, :cond_2

    .line 28
    .line 29
    invoke-virtual {p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->getStartCollabLiveData()Landroidx/lifecycle/H;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    new-instance v2, LU5/V;

    .line 40
    .line 41
    const/4 v3, 0x4

    .line 42
    invoke-direct {v2, p0, v3}, LU5/V;-><init>(Ljava/lang/Object;I)V

    .line 43
    .line 44
    .line 45
    new-instance v3, Lcom/apple/android/music/collection/mediaapi/fragment/StartCollabUpsellFragment$sam$androidx_lifecycle_Observer$0;

    .line 46
    .line 47
    invoke-direct {v3, v2}, Lcom/apple/android/music/collection/mediaapi/fragment/StartCollabUpsellFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0, v1, v3}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 51
    .line 52
    .line 53
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/social/lightidentity/a;->e1()Lq8/d5;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    iget-object v0, v0, Lq8/d5;->a0:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 58
    .line 59
    const/4 v1, 0x0

    .line 60
    invoke-virtual {v0, v1}, Landroid/view/View;->setEnabled(Z)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0}, Lcom/apple/android/music/social/lightidentity/a;->e1()Lq8/d5;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    iget-object v0, v0, Lq8/d5;->d0:Landroidx/databinding/p;

    .line 68
    .line 69
    const-string v2, "optionalViewstub"

    .line 70
    .line 71
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/fragment/h2;

    .line 75
    .line 76
    invoke-direct {v2, p2, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/h2;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;Lcom/apple/android/music/collection/mediaapi/fragment/StartCollabUpsellFragment;)V

    .line 77
    .line 78
    .line 79
    iget-object v3, v0, Landroidx/databinding/p;->a:Landroid/view/ViewStub;

    .line 80
    .line 81
    if-eqz v3, :cond_3

    .line 82
    .line 83
    iput-object v2, v0, Landroidx/databinding/p;->d:Landroid/view/ViewStub$OnInflateListener;

    .line 84
    .line 85
    :cond_3
    invoke-virtual {v0}, Landroidx/databinding/p;->a()Z

    .line 86
    .line 87
    .line 88
    move-result v2

    .line 89
    if-nez v2, :cond_6

    .line 90
    .line 91
    iget-object v2, v0, Landroidx/databinding/p;->a:Landroid/view/ViewStub;

    .line 92
    .line 93
    if-eqz v2, :cond_4

    .line 94
    .line 95
    const v3, 0x7f0d016e

    .line 96
    .line 97
    .line 98
    invoke-virtual {v2, v3}, Landroid/view/ViewStub;->setLayoutResource(I)V

    .line 99
    .line 100
    .line 101
    :cond_4
    iget-object v0, v0, Landroidx/databinding/p;->a:Landroid/view/ViewStub;

    .line 102
    .line 103
    if-eqz v0, :cond_5

    .line 104
    .line 105
    invoke-virtual {v0}, Landroid/view/ViewStub;->inflate()Landroid/view/View;

    .line 106
    .line 107
    .line 108
    :cond_5
    invoke-virtual {p0}, Lcom/apple/android/music/social/lightidentity/a;->e1()Lq8/d5;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    invoke-virtual {p0}, Lcom/apple/android/music/social/lightidentity/a;->f1()Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;

    .line 113
    .line 114
    .line 115
    move-result-object v2

    .line 116
    invoke-virtual {v2}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->getUpsellWarningMessage()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v2

    .line 120
    invoke-virtual {v0, v2}, Lq8/d5;->t0(Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    :cond_6
    const v0, 0x7f0a02a2

    .line 124
    .line 125
    .line 126
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    const/16 v2, 0x8

    .line 131
    .line 132
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 133
    .line 134
    .line 135
    if-eqz p3, :cond_7

    .line 136
    .line 137
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/fragment/StartCollabUpsellFragment;->h:Ljava/lang/String;

    .line 138
    .line 139
    invoke-virtual {p3, v0}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 140
    .line 141
    .line 142
    move-result p3

    .line 143
    const/4 v0, 0x1

    .line 144
    if-ne p3, v0, :cond_7

    .line 145
    .line 146
    move v1, v0

    .line 147
    :cond_7
    if-eqz p2, :cond_8

    .line 148
    .line 149
    invoke-virtual {p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->getInProgressLiveData()Landroidx/lifecycle/H;

    .line 150
    .line 151
    .line 152
    move-result-object p2

    .line 153
    if-eqz p2, :cond_8

    .line 154
    .line 155
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 156
    .line 157
    .line 158
    move-result-object p3

    .line 159
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/i2;

    .line 160
    .line 161
    invoke-direct {v0, v1, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/i2;-><init>(ZLcom/apple/android/music/collection/mediaapi/fragment/StartCollabUpsellFragment;)V

    .line 162
    .line 163
    .line 164
    new-instance p0, Lcom/apple/android/music/collection/mediaapi/fragment/StartCollabUpsellFragment$sam$androidx_lifecycle_Observer$0;

    .line 165
    .line 166
    invoke-direct {p0, v0}, Lcom/apple/android/music/collection/mediaapi/fragment/StartCollabUpsellFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 167
    .line 168
    .line 169
    invoke-virtual {p2, p3, p0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 170
    .line 171
    .line 172
    :cond_8
    return-object p1
.end method

.method public final onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    const-string v0, "outState"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Landroidx/fragment/app/DialogFragment;->onSaveInstanceState(Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    const/4 v0, 0x0

    .line 14
    if-eqz p0, :cond_0

    .line 15
    .line 16
    invoke-virtual {p0}, Landroid/app/Activity;->isChangingConfigurations()Z

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    const/4 v1, 0x1

    .line 21
    if-ne p0, v1, :cond_0

    .line 22
    .line 23
    move v0, v1

    .line 24
    :cond_0
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/StartCollabUpsellFragment;->h:Ljava/lang/String;

    .line 25
    .line 26
    invoke-virtual {p1, p0, v0}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 27
    .line 28
    .line 29
    return-void
.end method
