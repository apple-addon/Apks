.class public final synthetic LBa/i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LBa/i;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LBa/i;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    iget-object v2, p0, LBa/i;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LBa/i;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    sget p0, Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment;->c:I

    .line 11
    .line 12
    check-cast v2, Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment;

    .line 13
    .line 14
    invoke-virtual {v2}, LYb/f;->dismissAlertDialog()V

    .line 15
    .line 16
    .line 17
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    .line 19
    return-object p0

    .line 20
    :pswitch_0
    check-cast v2, Lm0/q;

    .line 21
    .line 22
    iget-object p0, v2, Lm0/q;->a:Ll0/m1;

    .line 23
    .line 24
    invoke-virtual {p0}, Ll0/m1;->d()Lk0/b;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0

    .line 29
    :pswitch_1
    check-cast v2, Ll0/b1;

    .line 30
    .line 31
    iget-object p0, v2, Ll0/b1;->U:Lm0/q;

    .line 32
    .line 33
    sget-object v0, Lm0/L;->Selection:Lm0/L;

    .line 34
    .line 35
    invoke-virtual {p0, v0}, Lm0/q;->w(Lm0/L;)V

    .line 36
    .line 37
    .line 38
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 39
    .line 40
    return-object p0

    .line 41
    :pswitch_2
    check-cast v2, Ljava/lang/IllegalStateException;

    .line 42
    .line 43
    invoke-virtual {v2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    const-string v0, "loadUserProfile() failed: "

    .line 48
    .line 49
    invoke-static {v0, p0}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    return-object p0

    .line 54
    :pswitch_3
    sget p0, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->g:I

    .line 55
    .line 56
    check-cast v2, Lcom/apple/android/music/social/fragments/SocialProfileFragment;

    .line 57
    .line 58
    invoke-static {v2, v1, v0, v1}, LYb/f;->dismissModalBottomSheet$default(LYb/f;Loi/a;ILjava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v2}, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->t1()Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    invoke-virtual {p0}, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;->unblockProfile()V

    .line 66
    .line 67
    .line 68
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 69
    .line 70
    return-object p0

    .line 71
    :pswitch_4
    sget p0, Lcom/apple/android/music/settings2/fragment/RestrictionsSettingsFragment;->e:I

    .line 72
    .line 73
    check-cast v2, Lcom/apple/android/music/settings2/fragment/RestrictionsSettingsFragment;

    .line 74
    .line 75
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    instance-of v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 80
    .line 81
    if-eqz v0, :cond_0

    .line 82
    .line 83
    move-object v1, p0

    .line 84
    check-cast v1, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 85
    .line 86
    :cond_0
    if-eqz v1, :cond_1

    .line 87
    .line 88
    new-instance p0, Lcom/apple/android/music/utils/K0;

    .line 89
    .line 90
    const-string v0, "korAgeVerificationUrl"

    .line 91
    .line 92
    invoke-direct {p0, v0}, Lcom/apple/android/music/utils/K0;-><init>(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v1, p0}, Lcom/apple/android/music/common/activity/BaseActivity;->q0(Lcom/apple/android/music/utils/K0;)V

    .line 96
    .line 97
    .line 98
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 99
    .line 100
    return-object p0

    .line 101
    :pswitch_5
    check-cast v2, Lcom/apple/android/music/data/emoji/db/EmojiDatabase_Impl;

    .line 102
    .line 103
    invoke-static {v2}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase_Impl;->b(Lcom/apple/android/music/data/emoji/db/EmojiDatabase_Impl;)Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    return-object p0

    .line 108
    :pswitch_6
    check-cast v2, Lcom/apple/android/music/common/views/Q;

    .line 109
    .line 110
    invoke-virtual {v2}, Landroidx/fragment/app/o;->requireParentFragment()Landroidx/fragment/app/o;

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireParentFragment()Landroidx/fragment/app/o;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    const-string v0, "requireParentFragment(...)"

    .line 119
    .line 120
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    return-object p0

    .line 124
    :pswitch_7
    new-instance p0, Lcom/apple/android/music/common/views/b0;

    .line 125
    .line 126
    const v0, 0x7f0a007d

    .line 127
    .line 128
    .line 129
    invoke-direct {p0, v0}, Lcom/apple/android/music/common/views/b0;-><init>(I)V

    .line 130
    .line 131
    .line 132
    check-cast v2, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;

    .line 133
    .line 134
    invoke-virtual {v2, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 135
    .line 136
    .line 137
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 138
    .line 139
    return-object p0

    .line 140
    :pswitch_8
    check-cast v2, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;

    .line 141
    .line 142
    invoke-static {v2}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->j(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;)Landroidx/lifecycle/H;

    .line 143
    .line 144
    .line 145
    move-result-object p0

    .line 146
    return-object p0

    .line 147
    :pswitch_9
    check-cast v2, Lz0/t0;

    .line 148
    .line 149
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object p0

    .line 153
    check-cast p0, Ljava/lang/Boolean;

    .line 154
    .line 155
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 156
    .line 157
    .line 158
    move-result p0

    .line 159
    xor-int/2addr p0, v0

    .line 160
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 161
    .line 162
    .line 163
    move-result-object p0

    .line 164
    invoke-interface {v2, p0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 165
    .line 166
    .line 167
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 168
    .line 169
    return-object p0

    .line 170
    nop

    .line 171
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
