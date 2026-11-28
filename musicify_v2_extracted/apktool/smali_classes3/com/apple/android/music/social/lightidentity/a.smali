.class public Lcom/apple/android/music/social/lightidentity/a;
.super Landroidx/fragment/app/DialogFragment;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0017\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Lcom/apple/android/music/social/lightidentity/a;",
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


# static fields
.field public static final synthetic g:I


# instance fields
.field public a:Lq8/d5;

.field public b:Lq8/i7;

.field public c:Z

.field public d:LSb/s1;

.field public e:Landroid/widget/Toast;

.field public final f:Landroidx/lifecycle/d0;


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/DialogFragment;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LF7/f;

    .line 5
    .line 6
    const/4 v1, 0x4

    .line 7
    invoke-direct {v0, p0, v1}, LF7/f;-><init>(Ljava/lang/Object;I)V

    .line 8
    .line 9
    .line 10
    new-instance v1, Lcom/apple/android/music/social/lightidentity/a$d;

    .line 11
    .line 12
    invoke-direct {v1, p0}, Lcom/apple/android/music/social/lightidentity/a$d;-><init>(Lcom/apple/android/music/social/lightidentity/a;)V

    .line 13
    .line 14
    .line 15
    sget-object v2, Lai/m;->NONE:Lai/m;

    .line 16
    .line 17
    new-instance v3, Lcom/apple/android/music/social/lightidentity/a$e;

    .line 18
    .line 19
    invoke-direct {v3, v1}, Lcom/apple/android/music/social/lightidentity/a$e;-><init>(Lcom/apple/android/music/social/lightidentity/a$d;)V

    .line 20
    .line 21
    .line 22
    invoke-static {v2, v3}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 27
    .line 28
    const-class v3, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;

    .line 29
    .line 30
    invoke-virtual {v2, v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    new-instance v3, Lcom/apple/android/music/social/lightidentity/a$f;

    .line 35
    .line 36
    invoke-direct {v3, v1}, Lcom/apple/android/music/social/lightidentity/a$f;-><init>(Lai/k;)V

    .line 37
    .line 38
    .line 39
    new-instance v4, Lcom/apple/android/music/social/lightidentity/a$g;

    .line 40
    .line 41
    invoke-direct {v4, v1}, Lcom/apple/android/music/social/lightidentity/a$g;-><init>(Lai/k;)V

    .line 42
    .line 43
    .line 44
    invoke-static {p0, v2, v3, v4, v0}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    iput-object v0, p0, Lcom/apple/android/music/social/lightidentity/a;->f:Landroidx/lifecycle/d0;

    .line 49
    .line 50
    return-void
.end method

.method public static g1(Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;)Z
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getAcceptedTerms()[Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    const-string v2, "displayName"

    .line 15
    .line 16
    invoke-static {v0, v2}, Lbi/n;->N([Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move v0, v1

    .line 22
    :goto_0
    if-eqz v0, :cond_2

    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    if-eqz p0, :cond_1

    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getAcceptedTerms()[Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    if-eqz p0, :cond_1

    .line 35
    .line 36
    const-string v0, "collaboration"

    .line 37
    .line 38
    invoke-static {p0, v0}, Lbi/n;->N([Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result p0

    .line 42
    goto :goto_1

    .line 43
    :cond_1
    move p0, v1

    .line 44
    :goto_1
    if-eqz p0, :cond_2

    .line 45
    .line 46
    const/4 p0, 0x1

    .line 47
    return p0

    .line 48
    :cond_2
    return v1
.end method


# virtual methods
.method public d1(Landroid/view/View;Lcom/apple/android/music/mediaapi/models/SocialProfile;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/social/lightidentity/a;->f1()Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->getUserName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    if-eqz p2, :cond_0

    .line 9
    .line 10
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/SocialProfile;->getTitle()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/social/lightidentity/a;->e1()Lq8/d5;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p0}, Lcom/apple/android/music/social/lightidentity/a;->f1()Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->getUserName()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    const/4 p2, 0x0

    .line 26
    if-eqz p0, :cond_1

    .line 27
    .line 28
    invoke-static {p0}, LGj/A;->k0(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    if-eqz p0, :cond_1

    .line 37
    .line 38
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 39
    .line 40
    .line 41
    move-result p0

    .line 42
    if-lez p0, :cond_1

    .line 43
    .line 44
    const/4 p2, 0x1

    .line 45
    :cond_1
    iget-object p0, p1, Lq8/d5;->a0:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 46
    .line 47
    invoke-virtual {p0, p2}, Landroid/view/View;->setEnabled(Z)V

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method public final e1()Lq8/d5;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/social/lightidentity/a;->a:Lq8/d5;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const-string p0, "binding"

    .line 7
    .line 8
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    throw p0
.end method

.method public final f1()Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/social/lightidentity/a;->f:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;

    .line 8
    .line 9
    return-object p0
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

.method public final h1()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isAdded()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    iget-object v1, p0, Lcom/apple/android/music/social/lightidentity/a;->e:Landroid/widget/Toast;

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-virtual {v1}, Landroid/widget/Toast;->cancel()V

    .line 18
    .line 19
    .line 20
    :cond_0
    const v1, 0x7f1409cf

    .line 21
    .line 22
    .line 23
    const/4 v2, 0x0

    .line 24
    invoke-static {v0, v1, v2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    .line 29
    .line 30
    .line 31
    iput-object v0, p0, Lcom/apple/android/music/social/lightidentity/a;->e:Landroid/widget/Toast;

    .line 32
    .line 33
    :cond_1
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 7

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/DialogFragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    new-instance v3, Lbb/a;

    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    invoke-direct {v3, p0, p1}, Lbb/a;-><init>(Ljava/lang/Object;I)V

    .line 8
    .line 9
    .line 10
    new-instance v4, LI/A0;

    .line 11
    .line 12
    const/4 p1, 0x3

    .line 13
    invoke-direct {v4, p0, p1}, LI/A0;-><init>(Ljava/lang/Object;I)V

    .line 14
    .line 15
    .line 16
    new-instance v5, Lbb/b;

    .line 17
    .line 18
    const/4 p1, 0x0

    .line 19
    invoke-direct {v5, p0, p1}, Lbb/b;-><init>(Ljava/lang/Object;I)V

    .line 20
    .line 21
    .line 22
    const-string v1, "temp_photo_upload.png"

    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    const/4 v6, 0x2

    .line 26
    move-object v0, p0

    .line 27
    invoke-static/range {v0 .. v6}, LSb/q1;->a(Landroidx/fragment/app/o;Ljava/lang/String;Ljava/lang/String;Loi/l;LI/A0;Loi/a;I)LSb/s1;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    iput-object p0, v0, Lcom/apple/android/music/social/lightidentity/a;->d:LSb/s1;

    .line 32
    .line 33
    return-void
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 3

    .line 1
    const/4 p3, 0x0

    .line 2
    const-string v0, "inflater"

    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/social/lightidentity/a;->f1()Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->parseArguments(Landroid/os/Bundle;)Ljava/util/Map;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    sget-object v1, Landroidx/databinding/g;->b:Lq8/W2;

    .line 20
    .line 21
    const v2, 0x7f0d0253

    .line 22
    .line 23
    .line 24
    invoke-static {p1, v2, p2, p3, v1}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Lq8/d5;

    .line 29
    .line 30
    const-string p2, "<set-?>"

    .line 31
    .line 32
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    iput-object p1, p0, Lcom/apple/android/music/social/lightidentity/a;->a:Lq8/d5;

    .line 36
    .line 37
    invoke-virtual {p0}, Lcom/apple/android/music/social/lightidentity/a;->e1()Lq8/d5;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p0}, Lcom/apple/android/music/social/lightidentity/a;->f1()Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    invoke-virtual {p2, v0}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->getUpsellTitle(Ljava/util/Map;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    invoke-virtual {p1, p2}, Lq8/d5;->r0(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0}, Lcom/apple/android/music/social/lightidentity/a;->e1()Lq8/d5;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-virtual {p0}, Lcom/apple/android/music/social/lightidentity/a;->f1()Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;

    .line 57
    .line 58
    .line 59
    move-result-object p2

    .line 60
    invoke-virtual {p2}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->getUpsellMessage()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    invoke-virtual {p1, p2}, Lq8/d5;->q0(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p0}, Lcom/apple/android/music/social/lightidentity/a;->e1()Lq8/d5;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    invoke-virtual {p0}, Lcom/apple/android/music/social/lightidentity/a;->f1()Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;

    .line 72
    .line 73
    .line 74
    move-result-object p2

    .line 75
    invoke-virtual {p2}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->getUpsellButtonLabel()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    invoke-virtual {p1, p2}, Lq8/d5;->o0(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p0}, Lcom/apple/android/music/social/lightidentity/a;->e1()Lq8/d5;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    invoke-virtual {p0}, Lcom/apple/android/music/social/lightidentity/a;->f1()Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;

    .line 87
    .line 88
    .line 89
    move-result-object p2

    .line 90
    invoke-virtual {p2}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->getUpsellTopImage()I

    .line 91
    .line 92
    .line 93
    move-result p2

    .line 94
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 95
    .line 96
    .line 97
    move-result-object p2

    .line 98
    invoke-virtual {p1, p2}, Lq8/d5;->s0(Ljava/lang/Integer;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {p0}, Lcom/apple/android/music/social/lightidentity/a;->e1()Lq8/d5;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    invoke-virtual {p0}, Lcom/apple/android/music/social/lightidentity/a;->f1()Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;

    .line 106
    .line 107
    .line 108
    move-result-object p2

    .line 109
    invoke-virtual {p2}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->getLoaderDisplayText()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object p2

    .line 113
    invoke-virtual {p1, p2}, Lq8/d5;->p0(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {p0}, Lcom/apple/android/music/social/lightidentity/a;->e1()Lq8/d5;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    new-instance p2, Lbb/c;

    .line 121
    .line 122
    invoke-direct {p2, p0, p3}, Lbb/c;-><init>(Ljava/lang/Object;I)V

    .line 123
    .line 124
    .line 125
    iget-object p1, p1, Lq8/d5;->X:Landroid/widget/ImageView;

    .line 126
    .line 127
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 128
    .line 129
    .line 130
    new-instance p1, Lcom/apple/android/music/social/lightidentity/a$c;

    .line 131
    .line 132
    invoke-direct {p1, p0}, Lcom/apple/android/music/social/lightidentity/a$c;-><init>(Lcom/apple/android/music/social/lightidentity/a;)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {p0}, Lcom/apple/android/music/social/lightidentity/a;->f1()Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;

    .line 136
    .line 137
    .line 138
    move-result-object p2

    .line 139
    invoke-virtual {p2, p1}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->setCallbacks(Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$a;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {p0}, Lcom/apple/android/music/social/lightidentity/a;->f1()Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    invoke-virtual {p1}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->checkForSelfIdentity()Z

    .line 147
    .line 148
    .line 149
    move-result p1

    .line 150
    const/4 p2, 0x0

    .line 151
    if-eqz p1, :cond_0

    .line 152
    .line 153
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    const-string v0, "getViewLifecycleOwner(...)"

    .line 158
    .line 159
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    invoke-static {p1}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 163
    .line 164
    .line 165
    move-result-object p1

    .line 166
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 167
    .line 168
    sget-object v0, LXj/b;->b:LXj/b;

    .line 169
    .line 170
    new-instance v1, Lcom/apple/android/music/social/lightidentity/a$a;

    .line 171
    .line 172
    invoke-direct {v1, p0, p2}, Lcom/apple/android/music/social/lightidentity/a$a;-><init>(Lcom/apple/android/music/social/lightidentity/a;Lkotlin/coroutines/Continuation;)V

    .line 173
    .line 174
    .line 175
    const/4 v2, 0x2

    .line 176
    invoke-static {p1, v0, p2, v1, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 177
    .line 178
    .line 179
    invoke-virtual {p0}, Lcom/apple/android/music/social/lightidentity/a;->e1()Lq8/d5;

    .line 180
    .line 181
    .line 182
    move-result-object p1

    .line 183
    new-instance v0, Lbb/d;

    .line 184
    .line 185
    invoke-direct {v0, p0, p3}, Lbb/d;-><init>(Ljava/lang/Object;I)V

    .line 186
    .line 187
    .line 188
    iget-object p1, p1, Lq8/d5;->a0:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 189
    .line 190
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 191
    .line 192
    .line 193
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/social/lightidentity/a;->e1()Lq8/d5;

    .line 194
    .line 195
    .line 196
    move-result-object p1

    .line 197
    iget-object p1, p1, Lq8/d5;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 198
    .line 199
    const-string v0, "subtitle"

    .line 200
    .line 201
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 202
    .line 203
    .line 204
    const/16 v0, 0xc

    .line 205
    .line 206
    invoke-static {p1, p2, p2, p3, v0}, Lcom/apple/android/music/utils/i1;->q(Landroid/widget/TextView;Landroid/util/AttributeSet;Lg8/a;ZI)V

    .line 207
    .line 208
    .line 209
    invoke-virtual {p0}, Lcom/apple/android/music/social/lightidentity/a;->e1()Lq8/d5;

    .line 210
    .line 211
    .line 212
    move-result-object p0

    .line 213
    iget-object p0, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 214
    .line 215
    const-string p1, "getRoot(...)"

    .line 216
    .line 217
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 218
    .line 219
    .line 220
    return-object p0
.end method

.method public final onResume()V
    .locals 3

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/o;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/DialogFragment;->getDialog()Landroid/app/Dialog;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-static {p0}, Lcom/apple/android/music/utils/f1;->j(Landroid/content/Context;)Z

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    const/4 v2, -0x1

    .line 29
    if-eqz p0, :cond_0

    .line 30
    .line 31
    const/4 p0, -0x2

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    move p0, v2

    .line 34
    :goto_0
    invoke-virtual {v0, p0, v2}, Landroid/view/Window;->setLayout(II)V

    .line 35
    .line 36
    .line 37
    const/16 p0, 0x50

    .line 38
    .line 39
    invoke-virtual {v0, p0}, Landroid/view/Window;->setGravity(I)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    iput v1, p0, Landroid/view/WindowManager$LayoutParams;->x:I

    .line 47
    .line 48
    iput v1, p0, Landroid/view/WindowManager$LayoutParams;->y:I

    .line 49
    .line 50
    invoke-virtual {v0, p0}, Landroid/view/Window;->setAttributes(Landroid/view/WindowManager$LayoutParams;)V

    .line 51
    .line 52
    .line 53
    :cond_1
    return-void
.end method

.method public final showLoader(Z)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/social/lightidentity/a;->e1()Lq8/d5;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/16 v2, 0x8

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    move v3, v2

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move v3, v1

    .line 13
    :goto_0
    iget-object v0, v0, Lq8/d5;->a0:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 14
    .line 15
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/social/lightidentity/a;->e1()Lq8/d5;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    if-eqz p1, :cond_1

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_1
    move v1, v2

    .line 26
    :goto_1
    iget-object p0, p0, Lq8/d5;->Y:Landroid/widget/LinearLayout;

    .line 27
    .line 28
    invoke-virtual {p0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 29
    .line 30
    .line 31
    return-void
.end method
