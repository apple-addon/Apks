.class public final synthetic Lcom/apple/android/music/social/fragments/onboarding/l;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Lcom/apple/android/music/social/fragments/onboarding/ProfileSetupStepFragment;

.field public final synthetic c:Landroid/content/Context;

.field public final synthetic d:Lz0/t0;

.field public final synthetic e:Lz0/t0;

.field public final synthetic f:Lz0/t0;

.field public final synthetic g:Lz0/t0;

.field public final synthetic h:Lz0/t0;

.field public final synthetic j:Lz0/t0;


# direct methods
.method public synthetic constructor <init>(ZLcom/apple/android/music/social/fragments/onboarding/ProfileSetupStepFragment;Landroid/content/Context;Lz0/t0;Lz0/t0;Lz0/t0;Lz0/t0;Lz0/t0;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lcom/apple/android/music/social/fragments/onboarding/l;->a:Z

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/social/fragments/onboarding/l;->b:Lcom/apple/android/music/social/fragments/onboarding/ProfileSetupStepFragment;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/social/fragments/onboarding/l;->c:Landroid/content/Context;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/social/fragments/onboarding/l;->d:Lz0/t0;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/social/fragments/onboarding/l;->e:Lz0/t0;

    .line 13
    .line 14
    iput-object p6, p0, Lcom/apple/android/music/social/fragments/onboarding/l;->f:Lz0/t0;

    .line 15
    .line 16
    iput-object p7, p0, Lcom/apple/android/music/social/fragments/onboarding/l;->g:Lz0/t0;

    .line 17
    .line 18
    iput-object p8, p0, Lcom/apple/android/music/social/fragments/onboarding/l;->h:Lz0/t0;

    .line 19
    .line 20
    iput-object p9, p0, Lcom/apple/android/music/social/fragments/onboarding/l;->j:Lz0/t0;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 12

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/social/fragments/onboarding/l;->a:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/social/fragments/onboarding/l;->d:Lz0/t0;

    .line 9
    .line 10
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 11
    .line 12
    invoke-interface {v0, v1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/apple/android/music/social/fragments/onboarding/l;->e:Lz0/t0;

    .line 16
    .line 17
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Ljava/lang/String;

    .line 22
    .line 23
    const-string v1, "@"

    .line 24
    .line 25
    invoke-static {v0, v1}, LGj/A;->V(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iget-object v1, p0, Lcom/apple/android/music/social/fragments/onboarding/l;->b:Lcom/apple/android/music/social/fragments/onboarding/ProfileSetupStepFragment;

    .line 30
    .line 31
    invoke-virtual {v1}, Lcom/apple/android/music/social/fragments/onboarding/ProfileSetupStepFragment;->h1()Lcom/apple/android/music/social/viewmodel/SocialProfileSetupViewModel;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    iget-object v3, p0, Lcom/apple/android/music/social/fragments/onboarding/l;->f:Lz0/t0;

    .line 36
    .line 37
    invoke-interface {v3}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    check-cast v4, Landroid/net/Uri;

    .line 42
    .line 43
    const/4 v5, 0x0

    .line 44
    if-eqz v4, :cond_1

    .line 45
    .line 46
    sget-object v6, Landroid/net/Uri;->EMPTY:Landroid/net/Uri;

    .line 47
    .line 48
    invoke-virtual {v4, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v6

    .line 52
    if-nez v6, :cond_1

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_1
    move-object v4, v5

    .line 56
    :goto_0
    invoke-virtual {v2, v4}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->setCroppedImageFileUri(Landroid/net/Uri;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v1}, Lcom/apple/android/music/social/fragments/onboarding/ProfileSetupStepFragment;->h1()Lcom/apple/android/music/social/viewmodel/SocialProfileSetupViewModel;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    invoke-interface {v3}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v4

    .line 67
    check-cast v4, Landroid/net/Uri;

    .line 68
    .line 69
    if-eqz v4, :cond_2

    .line 70
    .line 71
    invoke-interface {v3}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    check-cast v3, Landroid/net/Uri;

    .line 76
    .line 77
    sget-object v4, Landroid/net/Uri;->EMPTY:Landroid/net/Uri;

    .line 78
    .line 79
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result v3

    .line 83
    if-nez v3, :cond_2

    .line 84
    .line 85
    const/4 v3, 0x1

    .line 86
    goto :goto_1

    .line 87
    :cond_2
    const/4 v3, 0x0

    .line 88
    :goto_1
    invoke-virtual {v2, v3}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->setHasProfileImageChanged(Z)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v1}, Lcom/apple/android/music/social/fragments/onboarding/ProfileSetupStepFragment;->h1()Lcom/apple/android/music/social/viewmodel/SocialProfileSetupViewModel;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    iget-object v2, p0, Lcom/apple/android/music/social/fragments/onboarding/l;->g:Lz0/t0;

    .line 96
    .line 97
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    check-cast v2, Ljava/lang/String;

    .line 102
    .line 103
    iget-object v3, p0, Lcom/apple/android/music/social/fragments/onboarding/l;->h:Lz0/t0;

    .line 104
    .line 105
    invoke-interface {v3}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v3

    .line 109
    check-cast v3, Ljava/lang/String;

    .line 110
    .line 111
    iget-object v4, p0, Lcom/apple/android/music/social/fragments/onboarding/l;->j:Lz0/t0;

    .line 112
    .line 113
    invoke-interface {v4}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v4

    .line 117
    check-cast v4, Ljava/lang/String;

    .line 118
    .line 119
    invoke-virtual {v1, v2, v0, v3, v4}, Lcom/apple/android/music/social/viewmodel/SocialProfileSetupViewModel;->createProfile(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    sget-object v6, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->GridItemButton:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 123
    .line 124
    sget-object v7, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 125
    .line 126
    new-instance v0, Lkotlin/Pair;

    .line 127
    .line 128
    const-string v1, "navigateTo"

    .line 129
    .line 130
    const-string v2, "Continue to Find Contacts"

    .line 131
    .line 132
    invoke-direct {v0, v1, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 133
    .line 134
    .line 135
    filled-new-array {v0}, [Lkotlin/Pair;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    invoke-static {v0}, Lbi/H;->r([Lkotlin/Pair;)Ljava/util/HashMap;

    .line 140
    .line 141
    .line 142
    move-result-object v11

    .line 143
    iget-object v5, p0, Lcom/apple/android/music/social/fragments/onboarding/l;->c:Landroid/content/Context;

    .line 144
    .line 145
    const/4 v9, 0x0

    .line 146
    const-string v8, "socialOnboardingSetupId"

    .line 147
    .line 148
    const/4 v10, 0x0

    .line 149
    invoke-static/range {v5 .. v11}, Lcom/apple/android/music/metrics/b;->t(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V

    .line 150
    .line 151
    .line 152
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 153
    .line 154
    return-object p0
.end method
