.class public final synthetic LN5/P;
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
    iput p2, p0, LN5/P;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LN5/P;->b:Ljava/lang/Object;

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
    iget-object v0, p0, LN5/P;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, LN5/P;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    new-instance p0, Lcom/apple/android/music/radio3/LiveRadioShowViewModel$a;

    .line 9
    .line 10
    check-cast v0, Lcom/apple/android/music/radio3/RadioScheduleFragment;

    .line 11
    .line 12
    iget-object v0, v0, Lcom/apple/android/music/radio3/RadioScheduleFragment;->a:Ljava/lang/String;

    .line 13
    .line 14
    invoke-direct {p0, v0}, Lcom/apple/android/music/radio3/LiveRadioShowViewModel$a;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-object p0

    .line 18
    :pswitch_0
    check-cast v0, Ljava/lang/Exception;

    .line 19
    .line 20
    invoke-static {v0}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->e(Ljava/lang/Exception;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0

    .line 25
    :pswitch_1
    check-cast v0, Lcom/apple/android/music/ui/modal/b1;

    .line 26
    .line 27
    iget-object p0, v0, Lcom/apple/android/music/ui/modal/b1;->e:Loi/a;

    .line 28
    .line 29
    if-eqz p0, :cond_0

    .line 30
    .line 31
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 35
    .line 36
    return-object p0

    .line 37
    :pswitch_2
    sget p0, Lcom/apple/android/music/social/fragments/SocialEditProfileOptionsFragment;->g:F

    .line 38
    .line 39
    sget-object p0, Landroid/net/Uri;->EMPTY:Landroid/net/Uri;

    .line 40
    .line 41
    check-cast v0, Lcom/apple/android/music/social/fragments/SocialEditProfileOptionsFragment;

    .line 42
    .line 43
    const/4 v1, 0x0

    .line 44
    const/4 v2, 0x1

    .line 45
    invoke-static {v0, v1, p0, v2}, Lcom/apple/android/music/social/fragments/SocialEditProfileOptionsFragment;->h1(Lcom/apple/android/music/social/fragments/SocialEditProfileOptionsFragment;Ljava/lang/String;Landroid/net/Uri;I)V

    .line 46
    .line 47
    .line 48
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 49
    .line 50
    return-object p0

    .line 51
    :pswitch_3
    sget p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->U:I

    .line 52
    .line 53
    const p0, 0x7f14011b

    .line 54
    .line 55
    .line 56
    check-cast v0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;

    .line 57
    .line 58
    invoke-virtual {v0, p0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    const-string v1, "getString(...)"

    .line 63
    .line 64
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    const-string v1, "edit-country"

    .line 68
    .line 69
    filled-new-array {v1}, [Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    invoke-static {v0, p0, v1}, Lcom/google/android/gms/internal/measurement/h0;->h(Landroidx/fragment/app/o;Ljava/lang/String;[Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 77
    .line 78
    return-object p0

    .line 79
    :pswitch_4
    sget-object p0, Lcom/apple/android/music/listennow/ListenNowFragment;->d0:Lcom/apple/android/music/model/notifications/BannerTargetLocation;

    .line 80
    .line 81
    new-instance p0, Lcom/apple/android/music/listennow/ListenNowFragment$d;

    .line 82
    .line 83
    check-cast v0, Lcom/apple/android/music/listennow/ListenNowFragment;

    .line 84
    .line 85
    invoke-direct {p0, v0}, Lcom/apple/android/music/listennow/ListenNowFragment$d;-><init>(Lcom/apple/android/music/listennow/ListenNowFragment;)V

    .line 86
    .line 87
    .line 88
    return-object p0

    .line 89
    :pswitch_5
    sget p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->U:I

    .line 90
    .line 91
    new-instance p0, Lcom/apple/android/music/common/views/b0;

    .line 92
    .line 93
    const v1, 0x7f0a083b

    .line 94
    .line 95
    .line 96
    invoke-direct {p0, v1}, Lcom/apple/android/music/common/views/b0;-><init>(I)V

    .line 97
    .line 98
    .line 99
    check-cast v0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 100
    .line 101
    invoke-virtual {v0, p0}, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 102
    .line 103
    .line 104
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 105
    .line 106
    return-object p0

    .line 107
    :pswitch_6
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->e:Ljava/util/HashMap;

    .line 108
    .line 109
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 110
    .line 111
    check-cast v0, Loi/l;

    .line 112
    .line 113
    invoke-interface {v0, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 117
    .line 118
    return-object p0

    .line 119
    :pswitch_7
    check-cast v0, Ldb/b;

    .line 120
    .line 121
    iget-boolean p0, v0, Ldb/b;->f:Z

    .line 122
    .line 123
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 124
    .line 125
    .line 126
    move-result-object p0

    .line 127
    invoke-static {p0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 128
    .line 129
    .line 130
    move-result-object p0

    .line 131
    return-object p0

    .line 132
    :pswitch_8
    sget p0, Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;->e:I

    .line 133
    .line 134
    check-cast v0, Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;

    .line 135
    .line 136
    invoke-virtual {v0}, Lcom/apple/android/music/common/fragment/a;->finish()V

    .line 137
    .line 138
    .line 139
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 140
    .line 141
    return-object p0

    .line 142
    :pswitch_9
    check-cast v0, LW/A;

    .line 143
    .line 144
    iget-object p0, v0, LW/A;->j:LW/A$b;

    .line 145
    .line 146
    if-eqz p0, :cond_1

    .line 147
    .line 148
    invoke-static {p0}, Lo1/s;->a(Lo1/r;)V

    .line 149
    .line 150
    .line 151
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 152
    .line 153
    return-object p0

    .line 154
    :pswitch_a
    new-instance p0, LU5/S;

    .line 155
    .line 156
    check-cast v0, Landroidx/work/impl/WorkDatabase_Impl;

    .line 157
    .line 158
    invoke-direct {p0, v0}, LU5/S;-><init>(Landroidx/room/w;)V

    .line 159
    .line 160
    .line 161
    return-object p0

    .line 162
    nop

    .line 163
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_a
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
