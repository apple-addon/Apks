.class public final Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;
.super LYb/f;
.source "MusicApp"

# interfaces
.implements LM9/m;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0007\u00b2\u0006\u000c\u0010\u0006\u001a\u00020\u00058\nX\u008a\u0084\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;",
        "LYb/f;",
        "LM9/m;",
        "<init>",
        "()V",
        "LSa/g0;",
        "state",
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
.field public static final synthetic h:I


# instance fields
.field public final a:Landroidx/lifecycle/d0;

.field public b:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

.field public c:Z

.field public d:Z

.field public final e:LF7/e;

.field public final f:LSb/w;

.field public final g:LF7/g;


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, LYb/f;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment$c;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment$c;-><init>(Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;)V

    .line 7
    .line 8
    .line 9
    sget-object v1, Lai/m;->NONE:Lai/m;

    .line 10
    .line 11
    new-instance v2, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment$d;

    .line 12
    .line 13
    invoke-direct {v2, v0}, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment$d;-><init>(Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment$c;)V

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
    const-class v2, Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    new-instance v2, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment$e;

    .line 29
    .line 30
    invoke-direct {v2, v0}, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment$e;-><init>(Lai/k;)V

    .line 31
    .line 32
    .line 33
    new-instance v3, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment$f;

    .line 34
    .line 35
    invoke-direct {v3, v0}, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment$f;-><init>(Lai/k;)V

    .line 36
    .line 37
    .line 38
    new-instance v4, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment$g;

    .line 39
    .line 40
    invoke-direct {v4, p0, v0}, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment$g;-><init>(Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;Lai/k;)V

    .line 41
    .line 42
    .line 43
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;->a:Landroidx/lifecycle/d0;

    .line 48
    .line 49
    new-instance v0, LF7/e;

    .line 50
    .line 51
    const/4 v1, 0x4

    .line 52
    invoke-direct {v0, p0, v1}, LF7/e;-><init>(Ljava/lang/Object;I)V

    .line 53
    .line 54
    .line 55
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;->e:LF7/e;

    .line 56
    .line 57
    new-instance v0, LSb/w;

    .line 58
    .line 59
    const/4 v1, 0x3

    .line 60
    invoke-direct {v0, p0, v1}, LSb/w;-><init>(Ljava/lang/Object;I)V

    .line 61
    .line 62
    .line 63
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;->f:LSb/w;

    .line 64
    .line 65
    new-instance v0, LF7/g;

    .line 66
    .line 67
    const/4 v1, 0x6

    .line 68
    invoke-direct {v0, p0, v1}, LF7/g;-><init>(Ljava/lang/Object;I)V

    .line 69
    .line 70
    .line 71
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;->g:LF7/g;

    .line 72
    .line 73
    return-void
.end method


# virtual methods
.method public final PageContent(Lz0/n;I)V
    .locals 15

    .line 1
    move-object/from16 v9, p1

    .line 2
    .line 3
    const v0, 0x15ce300a

    .line 4
    .line 5
    .line 6
    invoke-interface {v9, v0}, Lz0/n;->P(I)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;->s1()Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;->getState()LQj/x0;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {v0, v9}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 18
    .line 19
    .line 20
    move-result-object v12

    .line 21
    invoke-static {v9}, LGj/f;->m(Lz0/n;)Lmh/w;

    .line 22
    .line 23
    .line 24
    move-result-object v13

    .line 25
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 26
    .line 27
    const/4 v1, 0x6

    .line 28
    const/4 v2, 0x0

    .line 29
    invoke-static {v0, v13, v2, v1}, LGj/f;->k(LO0/i;Lmh/w;FI)LO0/i;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    sget-object v1, LSb/v;->a:LSb/v;

    .line 34
    .line 35
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    .line 37
    .line 38
    const/4 v14, 0x0

    .line 39
    const/16 v1, 0x186

    .line 40
    .line 41
    const/4 v3, 0x2

    .line 42
    invoke-static {v14, v2, v9, v1, v3}, LSb/v;->e(ZFLz0/n;II)LS/T0;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    sget-object v2, LRb/n;->c:Lz0/E1;

    .line 47
    .line 48
    invoke-interface {v9, v2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    check-cast v2, Lbc/l;

    .line 53
    .line 54
    iget v2, v2, Lbc/l;->b:F

    .line 55
    .line 56
    invoke-static {v2, v3}, LS/O0;->a(FI)LS/T0;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    invoke-static {v1, v2, v9}, LO2/j;->j(LS/T0;LS/R0;Lz0/n;)LS/T0;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    const v1, 0x7ae6c250

    .line 65
    .line 66
    .line 67
    invoke-interface {v9, v1}, Lz0/n;->P(I)V

    .line 68
    .line 69
    .line 70
    invoke-interface {v9, v12}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    invoke-interface {v9, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v3

    .line 78
    or-int/2addr v1, v3

    .line 79
    invoke-interface {v9}, Lz0/n;->A()Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v3

    .line 83
    if-nez v1, :cond_0

    .line 84
    .line 85
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 86
    .line 87
    if-ne v3, v1, :cond_1

    .line 88
    .line 89
    :cond_0
    new-instance v3, LI/F0;

    .line 90
    .line 91
    const/4 v1, 0x4

    .line 92
    invoke-direct {v3, p0, v1, v12}, LI/F0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    invoke-interface {v9, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    :cond_1
    move-object v8, v3

    .line 99
    check-cast v8, Loi/l;

    .line 100
    .line 101
    invoke-interface {v9}, Lz0/n;->J()V

    .line 102
    .line 103
    .line 104
    const/4 v6, 0x0

    .line 105
    const/4 v7, 0x0

    .line 106
    const/4 v1, 0x0

    .line 107
    const/4 v3, 0x0

    .line 108
    const/4 v4, 0x0

    .line 109
    const/4 v5, 0x0

    .line 110
    const/4 v10, 0x0

    .line 111
    const/16 v11, 0x1fa

    .line 112
    .line 113
    invoke-static/range {v0 .. v11}, LU/c;->a(LO0/i;LU/L;LS/T0;LS/e$m;LO0/e$a;LO/C;ZLK/X0;Loi/l;Lz0/n;II)V

    .line 114
    .line 115
    .line 116
    const p0, 0x7ae71aa8    # 5.999806E35f

    .line 117
    .line 118
    .line 119
    invoke-interface {v9, p0}, Lz0/n;->P(I)V

    .line 120
    .line 121
    .line 122
    invoke-interface {v12}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    check-cast p0, LSa/g0;

    .line 127
    .line 128
    iget-boolean p0, p0, LSa/g0;->a:Z

    .line 129
    .line 130
    if-eqz p0, :cond_2

    .line 131
    .line 132
    const/4 p0, 0x0

    .line 133
    const/4 v0, 0x1

    .line 134
    invoke-static {p0, v9, v14, v0}, LSb/E1;->a(LO0/i;Lz0/n;II)V

    .line 135
    .line 136
    .line 137
    :cond_2
    invoke-interface {v9}, Lz0/n;->J()V

    .line 138
    .line 139
    .line 140
    sget-object p0, LRb/n;->b:Lz0/E1;

    .line 141
    .line 142
    invoke-virtual {p0, v13}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 143
    .line 144
    .line 145
    move-result-object p0

    .line 146
    sget-object v0, Lcom/apple/android/music/settings2/fragment/o;->b:LH0/h;

    .line 147
    .line 148
    const/16 v1, 0x38

    .line 149
    .line 150
    invoke-static {p0, v0, v9, v1}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 151
    .line 152
    .line 153
    invoke-interface {v9}, Lz0/n;->J()V

    .line 154
    .line 155
    .line 156
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    const-string v2, "did_push_detail_screen"

    .line 9
    .line 10
    invoke-virtual {p1, v2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-ne v2, v1, :cond_0

    .line 15
    .line 16
    move v2, v1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move v2, v0

    .line 19
    :goto_0
    iput-boolean v2, p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;->c:Z

    .line 20
    .line 21
    if-eqz p1, :cond_1

    .line 22
    .line 23
    const-string v2, "did_resume_student_verification"

    .line 24
    .line 25
    invoke-virtual {p1, v2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    if-ne p1, v1, :cond_1

    .line 30
    .line 31
    move v0, v1

    .line 32
    :cond_1
    iput-boolean v0, p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;->d:Z

    .line 33
    .line 34
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    const-string v0, "requireActivity(...)"

    .line 39
    .line 40
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    invoke-static {p1}, LMa/a$a;->a(Landroidx/fragment/app/t;)Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    iput-object p1, p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;->b:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 48
    .line 49
    if-eqz p1, :cond_2

    .line 50
    .line 51
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {p1, v0}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->parseArguments(Landroid/os/Bundle;)V

    .line 56
    .line 57
    .line 58
    :cond_2
    iget-object p1, p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;->b:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 59
    .line 60
    if-nez p1, :cond_3

    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_3
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    if-eqz p0, :cond_4

    .line 68
    .line 69
    const-string v0, "url"

    .line 70
    .line 71
    invoke-virtual {p0, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    goto :goto_1

    .line 76
    :cond_4
    const/4 p0, 0x0

    .line 77
    :goto_1
    if-eqz p0, :cond_7

    .line 78
    .line 79
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    if-nez v0, :cond_5

    .line 84
    .line 85
    goto :goto_2

    .line 86
    :cond_5
    invoke-static {p0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    invoke-virtual {p0}, Landroid/net/Uri;->getQuery()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    if-eqz v0, :cond_7

    .line 95
    .line 96
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 97
    .line 98
    .line 99
    move-result v0

    .line 100
    if-nez v0, :cond_6

    .line 101
    .line 102
    goto :goto_2

    .line 103
    :cond_6
    invoke-virtual {p1, p0}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->setStudentVerificationTokens(Landroid/net/Uri;)V

    .line 104
    .line 105
    .line 106
    :cond_7
    :goto_2
    return-void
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
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onSaveInstanceState(Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    const-string v0, "did_push_detail_screen"

    .line 10
    .line 11
    iget-boolean v1, p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;->c:Z

    .line 12
    .line 13
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 14
    .line 15
    .line 16
    const-string v0, "did_resume_student_verification"

    .line 17
    .line 18
    iget-boolean p0, p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;->d:Z

    .line 19
    .line 20
    invoke-virtual {p1, v0, p0}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 3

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
    iget-object p1, p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;->b:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 10
    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    invoke-static {p0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-virtual {p0}, LO4/w;->f()Z

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    iget-boolean p2, p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;->c:Z

    .line 22
    .line 23
    const/4 v0, 0x0

    .line 24
    if-eqz p2, :cond_2

    .line 25
    .line 26
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    if-eqz p2, :cond_1

    .line 31
    .line 32
    const-string v1, "show_subscription_detail"

    .line 33
    .line 34
    invoke-virtual {p2, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    move-object p2, v0

    .line 40
    :goto_0
    if-nez p2, :cond_2

    .line 41
    .line 42
    const/4 p2, 0x0

    .line 43
    iput-boolean p2, p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;->c:Z

    .line 44
    .line 45
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->clearDetailsFragmentParams()V

    .line 46
    .line 47
    .line 48
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;->s1()Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    const/4 v1, 0x1

    .line 53
    invoke-virtual {p2, v1}, Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;->setLoading(Z)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->showDetailsForSubscription()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p2

    .line 60
    if-eqz p2, :cond_3

    .line 61
    .line 62
    invoke-virtual {p1, p2}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->loadSubscriptionDetails(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_3
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->isReady()Z

    .line 67
    .line 68
    .line 69
    move-result p2

    .line 70
    if-eqz p2, :cond_4

    .line 71
    .line 72
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->loadSubscriptionData()V

    .line 73
    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_4
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->restartService()V

    .line 77
    .line 78
    .line 79
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->getIsReadyLiveData()Landroidx/lifecycle/H;

    .line 80
    .line 81
    .line 82
    move-result-object p2

    .line 83
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    new-instance v2, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment$loadSubscriptions$1;

    .line 88
    .line 89
    invoke-direct {v2, p2, p1}, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment$loadSubscriptions$1;-><init>(Landroidx/lifecycle/H;Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {p2, v1, v2}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 93
    .line 94
    .line 95
    :goto_1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;->t1(Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {p0}, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;->s1()Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    invoke-virtual {p1}, Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;->observeSubscriptionChanges()V

    .line 103
    .line 104
    .line 105
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    const-string p2, "getViewLifecycleOwner(...)"

    .line 110
    .line 111
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    invoke-static {p1}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    new-instance p2, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment$a;

    .line 119
    .line 120
    invoke-direct {p2, p0, v0}, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment$a;-><init>(Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;Lkotlin/coroutines/Continuation;)V

    .line 121
    .line 122
    .line 123
    const/4 p0, 0x3

    .line 124
    invoke-static {p1, v0, v0, p2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 125
    .line 126
    .line 127
    return-void
.end method

.method public final s1()Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;->a:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;

    .line 8
    .line 9
    return-object p0
.end method

.method public final t1(Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->getSubscriptionsLiveData()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    new-instance v2, LI/G0;

    .line 10
    .line 11
    const/4 v3, 0x2

    .line 12
    invoke-direct {v2, p0, v3, p1}, LI/G0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    new-instance v3, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragmentKt$sam$androidx_lifecycle_Observer$0;

    .line 16
    .line 17
    invoke-direct {v3, v2}, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragmentKt$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1, v3}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->getSubscriptionDetailLiveData()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    new-instance v2, LBa/g;

    .line 32
    .line 33
    const/4 v3, 0x3

    .line 34
    invoke-direct {v2, p0, v3, p1}, LBa/g;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    new-instance v3, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragmentKt$sam$androidx_lifecycle_Observer$0;

    .line 38
    .line 39
    invoke-direct {v3, v2}, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragmentKt$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0, v1, v3}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->getPageAction()Landroidx/lifecycle/MutableLiveData;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    if-eqz v0, :cond_0

    .line 50
    .line 51
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    new-instance v2, Lcom/apple/android/music/player/s;

    .line 56
    .line 57
    const/4 v3, 0x1

    .line 58
    invoke-direct {v2, p0, v3, p1}, Lcom/apple/android/music/player/s;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    new-instance v3, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragmentKt$sam$androidx_lifecycle_Observer$0;

    .line 62
    .line 63
    invoke-direct {v3, v2}, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragmentKt$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0, v1, v3}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 67
    .line 68
    .line 69
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->getFusePurchaseResultLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    if-eqz v0, :cond_1

    .line 74
    .line 75
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/fragment/J1;

    .line 80
    .line 81
    const/4 v3, 0x1

    .line 82
    invoke-direct {v2, p0, v3, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/J1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    new-instance v3, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragmentKt$sam$androidx_lifecycle_Observer$0;

    .line 86
    .line 87
    invoke-direct {v3, v2}, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragmentKt$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v0, v1, v3}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 91
    .line 92
    .line 93
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;->getPartnerBuyParamsLiveData()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    if-eqz v0, :cond_2

    .line 98
    .line 99
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    new-instance v2, LD1/h;

    .line 104
    .line 105
    const/4 v3, 0x5

    .line 106
    invoke-direct {v2, p0, v3, p1}, LD1/h;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    new-instance p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragmentKt$sam$androidx_lifecycle_Observer$0;

    .line 110
    .line 111
    invoke-direct {p0, v2}, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragmentKt$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v0, v1, p0}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 115
    .line 116
    .line 117
    :cond_2
    return-void
.end method

.method public final u1(Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;->b:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 2
    .line 3
    if-eq p1, v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const-string v1, "getViewLifecycleOwner(...)"

    .line 11
    .line 12
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-static {v0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    new-instance v1, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment$b;

    .line 20
    .line 21
    const/4 v2, 0x0

    .line 22
    invoke-direct {v1, p1, p0, v2}, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment$b;-><init>(Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    const/4 p0, 0x3

    .line 26
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 27
    .line 28
    .line 29
    return-void
.end method
