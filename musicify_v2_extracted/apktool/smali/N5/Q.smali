.class public final synthetic LN5/Q;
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
    iput p2, p0, LN5/Q;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LN5/Q;->b:Ljava/lang/Object;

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
    .locals 9

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    iget-object v2, p0, LN5/Q;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LN5/Q;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    sget p0, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;->e:I

    .line 11
    .line 12
    check-cast v2, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;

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
    sget p0, Lx0/G0;->f:F

    .line 21
    .line 22
    sget v0, Lx0/G0;->g:F

    .line 23
    .line 24
    check-cast v2, Lx0/G0$b;

    .line 25
    .line 26
    invoke-virtual {v2}, Lx0/G0$b;->invoke()F

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    invoke-static {p0, v0, v1}, LO1/q;->m(FFF)F

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    new-instance v0, LO1/f;

    .line 35
    .line 36
    invoke-direct {v0, p0}, LO1/f;-><init>(F)V

    .line 37
    .line 38
    .line 39
    return-object v0

    .line 40
    :pswitch_1
    check-cast v2, Landroid/content/Context;

    .line 41
    .line 42
    invoke-static {v2}, LW4/f;->a(Landroid/content/Context;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    invoke-virtual {v2, p0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    const-string v0, "getDefaultSharedPreferences(...)"

    .line 51
    .line 52
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    return-object p0

    .line 56
    :pswitch_2
    check-cast v2, Landroid/net/Uri;

    .line 57
    .line 58
    invoke-static {v2}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->a(Landroid/net/Uri;)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    return-object p0

    .line 63
    :pswitch_3
    sget p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->U:I

    .line 64
    .line 65
    check-cast v2, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;

    .line 66
    .line 67
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    instance-of v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 72
    .line 73
    const/4 v1, 0x0

    .line 74
    if-eqz v0, :cond_0

    .line 75
    .line 76
    check-cast p0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_0
    move-object p0, v1

    .line 80
    :goto_0
    if-eqz p0, :cond_2

    .line 81
    .line 82
    invoke-static {p0}, Lcom/apple/android/music/utils/i;->v(Landroid/content/Context;)Z

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    if-eqz v0, :cond_1

    .line 87
    .line 88
    invoke-static {v2}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 89
    .line 90
    .line 91
    move-result-object v3

    .line 92
    iget-object v6, v2, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->b:LO4/L;

    .line 93
    .line 94
    const/4 v7, 0x0

    .line 95
    const v4, 0x7f0a00c9

    .line 96
    .line 97
    .line 98
    const/4 v5, 0x0

    .line 99
    const/16 v8, 0xa

    .line 100
    .line 101
    invoke-static/range {v3 .. v8}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 102
    .line 103
    .line 104
    goto :goto_1

    .line 105
    :cond_1
    invoke-static {p0, v1}, LNj/K;->k(Lcom/apple/android/music/common/activity/BaseActivity;Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    :cond_2
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 109
    .line 110
    return-object p0

    .line 111
    :pswitch_4
    check-cast v2, Lcom/apple/android/music/profiles/CuratorLabelFragment;

    .line 112
    .line 113
    invoke-virtual {v2}, Lcom/apple/android/music/profiles/CuratorLabelFragment;->reload()V

    .line 114
    .line 115
    .line 116
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 117
    .line 118
    return-object p0

    .line 119
    :pswitch_5
    sget-object p0, Lcom/apple/android/music/listennow/ListenNowFragment;->d0:Lcom/apple/android/music/model/notifications/BannerTargetLocation;

    .line 120
    .line 121
    new-instance p0, Lcom/apple/android/music/listennow/ListenNowFragment$c;

    .line 122
    .line 123
    check-cast v2, Lcom/apple/android/music/listennow/ListenNowFragment;

    .line 124
    .line 125
    invoke-direct {p0, v2}, Lcom/apple/android/music/listennow/ListenNowFragment$c;-><init>(Lcom/apple/android/music/listennow/ListenNowFragment;)V

    .line 126
    .line 127
    .line 128
    return-object p0

    .line 129
    :pswitch_6
    sget p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->U:I

    .line 130
    .line 131
    check-cast v2, Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 132
    .line 133
    invoke-virtual {v2}, LYb/f;->scrollToTop()V

    .line 134
    .line 135
    .line 136
    invoke-virtual {v2}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    invoke-virtual {p0, v1, v1, v1, v0}, Lcom/apple/android/music/library2/LibraryViewModel;->notifyModeChanged(ZZZZ)V

    .line 141
    .line 142
    .line 143
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 144
    .line 145
    return-object p0

    .line 146
    :pswitch_7
    check-cast v2, LVb/s;

    .line 147
    .line 148
    iget p0, v2, LVb/s;->a:F

    .line 149
    .line 150
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 151
    .line 152
    .line 153
    move-result-object p0

    .line 154
    return-object p0

    .line 155
    :pswitch_8
    check-cast v2, LK/p1;

    .line 156
    .line 157
    iget-object p0, v2, LK/p1;->e:Lz0/A0;

    .line 158
    .line 159
    invoke-virtual {p0}, Lz0/q1;->p()I

    .line 160
    .line 161
    .line 162
    move-result p0

    .line 163
    if-lez p0, :cond_3

    .line 164
    .line 165
    iget-object p0, v2, LK/p1;->e:Lz0/A0;

    .line 166
    .line 167
    invoke-virtual {p0}, Lz0/q1;->p()I

    .line 168
    .line 169
    .line 170
    move-result p0

    .line 171
    const v2, 0x7fffffff

    .line 172
    .line 173
    .line 174
    if-eq p0, v2, :cond_3

    .line 175
    .line 176
    goto :goto_2

    .line 177
    :cond_3
    move v0, v1

    .line 178
    :goto_2
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 179
    .line 180
    .line 181
    move-result-object p0

    .line 182
    return-object p0

    .line 183
    :pswitch_9
    new-instance p0, LU5/f;

    .line 184
    .line 185
    check-cast v2, Landroidx/work/impl/WorkDatabase_Impl;

    .line 186
    .line 187
    invoke-direct {p0, v2}, LU5/f;-><init>(Landroidx/room/w;)V

    .line 188
    .line 189
    .line 190
    return-object p0

    .line 191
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
