.class public final synthetic Lcom/apple/android/music/social/fragments/onboarding/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Landroid/content/Context;

.field public final synthetic b:Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment;

.field public final synthetic c:Lz0/t0;

.field public final synthetic d:Lz0/t0;


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment;Lz0/t0;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/social/fragments/onboarding/c;->a:Landroid/content/Context;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/social/fragments/onboarding/c;->b:Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/social/fragments/onboarding/c;->c:Lz0/t0;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/social/fragments/onboarding/c;->d:Lz0/t0;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    check-cast p1, Lab/a$a;

    .line 2
    .line 3
    const-string v0, "contact"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sget-object v0, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_NONE:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/apple/android/music/social/fragments/onboarding/c;->a:Landroid/content/Context;

    .line 11
    .line 12
    iget-object v2, p1, Lab/a$a;->g:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 13
    .line 14
    if-ne v2, v0, :cond_0

    .line 15
    .line 16
    iget-object p0, p0, Lcom/apple/android/music/social/fragments/onboarding/c;->c:Lz0/t0;

    .line 17
    .line 18
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    check-cast p0, Ljava/lang/String;

    .line 23
    .line 24
    if-eqz p0, :cond_9

    .line 25
    .line 26
    new-instance p1, Landroid/content/Intent;

    .line 27
    .line 28
    const-string v0, "android.intent.action.SEND"

    .line 29
    .line 30
    invoke-direct {p1, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    const-string v0, "text/plain"

    .line 34
    .line 35
    invoke-virtual {p1, v0}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    .line 36
    .line 37
    .line 38
    const-string v0, "android.intent.extra.TEXT"

    .line 39
    .line 40
    invoke-virtual {p1, v0, p0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 41
    .line 42
    .line 43
    const/4 p0, 0x0

    .line 44
    invoke-static {p1, p0}, Landroid/content/Intent;->createChooser(Landroid/content/Intent;Ljava/lang/CharSequence;)Landroid/content/Intent;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    invoke-virtual {v1, p0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 49
    .line 50
    .line 51
    goto/16 :goto_4

    .line 52
    .line 53
    :cond_0
    iget-object v3, p0, Lcom/apple/android/music/social/fragments/onboarding/c;->b:Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment;

    .line 54
    .line 55
    invoke-virtual {v3}, Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment;->h1()Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    iget-object p0, p0, Lcom/apple/android/music/social/fragments/onboarding/c;->d:Lz0/t0;

    .line 60
    .line 61
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    check-cast p0, Ljava/util/Map;

    .line 66
    .line 67
    const-string v5, "SheetContent$lambda$15(...)"

    .line 68
    .line 69
    invoke-static {p0, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    if-ne v2, v0, :cond_1

    .line 73
    .line 74
    goto/16 :goto_4

    .line 75
    .line 76
    :cond_1
    iget-object v0, p1, Lab/a$a;->b:Ljava/lang/String;

    .line 77
    .line 78
    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v5

    .line 82
    check-cast v5, Lcom/apple/android/music/model/SocialProfileStatus;

    .line 83
    .line 84
    if-nez v5, :cond_2

    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_2
    move-object v2, v5

    .line 88
    :goto_0
    sget-object v5, Lcom/apple/android/music/social/fragments/onboarding/g;->a:[I

    .line 89
    .line 90
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 91
    .line 92
    .line 93
    move-result v6

    .line 94
    aget v6, v5, v6

    .line 95
    .line 96
    const/4 v7, 0x1

    .line 97
    if-ne v6, v7, :cond_4

    .line 98
    .line 99
    iget-boolean p1, p1, Lab/a$a;->h:Z

    .line 100
    .line 101
    if-eqz p1, :cond_3

    .line 102
    .line 103
    sget-object p1, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_FOLLOW_REQUESTED:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 104
    .line 105
    goto :goto_1

    .line 106
    :cond_3
    sget-object p1, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_FOLLOWING:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 107
    .line 108
    goto :goto_1

    .line 109
    :cond_4
    sget-object p1, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_NOT_FOLLOWING:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 110
    .line 111
    :goto_1
    new-instance v6, Lkotlin/Pair;

    .line 112
    .line 113
    invoke-direct {v6, v0, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    invoke-static {p0, v6}, Lbi/H;->w(Ljava/util/Map;Lkotlin/Pair;)Ljava/util/Map;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    check-cast p0, Ljava/util/Map;

    .line 121
    .line 122
    invoke-virtual {v3}, Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment;->h1()Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel;

    .line 123
    .line 124
    .line 125
    move-result-object v3

    .line 126
    invoke-virtual {v3}, Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel;->getStatusOverrides()Landroidx/lifecycle/MutableLiveData;

    .line 127
    .line 128
    .line 129
    move-result-object v3

    .line 130
    invoke-virtual {v3, p0}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 134
    .line 135
    sget-object p0, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_NOT_FOLLOWING:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 136
    .line 137
    if-ne p1, p0, :cond_6

    .line 138
    .line 139
    sget-object p0, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_FOLLOW_REQUESTED:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 140
    .line 141
    if-ne v2, p0, :cond_5

    .line 142
    .line 143
    invoke-virtual {v4, v0}, Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel;->cancelContactFollowRequest(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    goto :goto_2

    .line 147
    :cond_5
    invoke-virtual {v4, v0}, Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel;->unfollowContact(Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    goto :goto_2

    .line 151
    :cond_6
    invoke-virtual {v4, v0}, Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel;->followContact(Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    :goto_2
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 155
    .line 156
    .line 157
    move-result p0

    .line 158
    aget p0, v5, p0

    .line 159
    .line 160
    if-eq p0, v7, :cond_8

    .line 161
    .line 162
    const/4 p1, 0x2

    .line 163
    if-eq p0, p1, :cond_7

    .line 164
    .line 165
    const-string p0, "follow"

    .line 166
    .line 167
    goto :goto_3

    .line 168
    :cond_7
    const-string p0, "removeFollowRequest"

    .line 169
    .line 170
    goto :goto_3

    .line 171
    :cond_8
    const-string p0, "unfollow"

    .line 172
    .line 173
    :goto_3
    sget-object v2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->socialOnBoardingFriendsFinder:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 174
    .line 175
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 176
    .line 177
    new-instance p1, Lkotlin/Pair;

    .line 178
    .line 179
    const-string v0, "action"

    .line 180
    .line 181
    invoke-direct {p1, v0, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 182
    .line 183
    .line 184
    filled-new-array {p1}, [Lkotlin/Pair;

    .line 185
    .line 186
    .line 187
    move-result-object p0

    .line 188
    invoke-static {p0}, Lbi/H;->r([Lkotlin/Pair;)Ljava/util/HashMap;

    .line 189
    .line 190
    .line 191
    move-result-object v7

    .line 192
    const/4 v4, 0x0

    .line 193
    const/4 v5, 0x0

    .line 194
    const/4 v6, 0x0

    .line 195
    invoke-static/range {v1 .. v7}, Lcom/apple/android/music/metrics/b;->t(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V

    .line 196
    .line 197
    .line 198
    :cond_9
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 199
    .line 200
    return-object p0
.end method
