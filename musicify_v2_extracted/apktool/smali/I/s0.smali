.class public final synthetic LI/s0;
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
    iput p2, p0, LI/s0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LI/s0;->b:Ljava/lang/Object;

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
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    iget-object v2, p0, LI/s0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LI/s0;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    sget p0, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;->e:I

    .line 11
    .line 12
    new-instance p0, Lcom/apple/android/music/ui/modal/a;

    .line 13
    .line 14
    check-cast v2, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;

    .line 15
    .line 16
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const/4 v1, 0x0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    const v3, 0x7f140891

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    move-object v0, v1

    .line 32
    :goto_0
    new-instance v3, LN5/Q;

    .line 33
    .line 34
    const/16 v4, 0xa

    .line 35
    .line 36
    invoke-direct {v3, v2, v4}, LN5/Q;-><init>(Ljava/lang/Object;I)V

    .line 37
    .line 38
    .line 39
    invoke-direct {p0, v0, v1, v3}, Lcom/apple/android/music/ui/modal/a;-><init>(Ljava/lang/String;Ljava/lang/String;Loi/a;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v2, p0}, LYb/f;->showAlertDialog(Lcom/apple/android/music/ui/modal/a;)V

    .line 43
    .line 44
    .line 45
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 46
    .line 47
    return-object p0

    .line 48
    :pswitch_0
    check-cast v2, Ll0/b1;

    .line 49
    .line 50
    iget-object p0, v2, Ll0/b1;->X:Lb0/T0;

    .line 51
    .line 52
    invoke-virtual {p0}, Lb0/T0;->a()I

    .line 53
    .line 54
    .line 55
    move-result p0

    .line 56
    const/4 v3, 0x6

    .line 57
    if-ne p0, v3, :cond_1

    .line 58
    .line 59
    sget-object p0, Lp1/o0;->i:Lz0/E1;

    .line 60
    .line 61
    invoke-static {v2, p0}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    check-cast p0, LT0/o;

    .line 66
    .line 67
    invoke-interface {p0, v0}, LT0/o;->d(I)Z

    .line 68
    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_1
    const/4 v3, 0x5

    .line 72
    if-ne p0, v3, :cond_2

    .line 73
    .line 74
    sget-object p0, Lp1/o0;->i:Lz0/E1;

    .line 75
    .line 76
    invoke-static {v2, p0}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    check-cast p0, LT0/o;

    .line 81
    .line 82
    const/4 v1, 0x2

    .line 83
    invoke-interface {p0, v1}, LT0/o;->d(I)Z

    .line 84
    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_2
    const/4 v3, 0x7

    .line 88
    if-ne p0, v3, :cond_3

    .line 89
    .line 90
    invoke-virtual {v2}, Ll0/b1;->x2()Lp1/a1;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    invoke-interface {p0}, Lp1/a1;->b()V

    .line 95
    .line 96
    .line 97
    goto :goto_1

    .line 98
    :cond_3
    move v0, v1

    .line 99
    :goto_1
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    return-object p0

    .line 104
    :pswitch_1
    sget p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->U:I

    .line 105
    .line 106
    check-cast v2, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;

    .line 107
    .line 108
    invoke-virtual {v2}, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->s1()Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    invoke-virtual {p0, v0}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->setSignOutDialogOpen(Z)V

    .line 113
    .line 114
    .line 115
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 116
    .line 117
    return-object p0

    .line 118
    :pswitch_2
    sget-object p0, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->l:Lcom/apple/android/music/search/d;

    .line 119
    .line 120
    new-instance p0, Lcom/apple/android/music/search2/SearchLandingEpoxyController;

    .line 121
    .line 122
    check-cast v2, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;

    .line 123
    .line 124
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    invoke-virtual {v2}, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->t1()Lcom/apple/android/music/search2/SearchLandingViewModel;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    iget-object v2, v2, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->f:Lai/t;

    .line 133
    .line 134
    invoke-virtual {v2}, Lai/t;->getValue()Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v2

    .line 138
    check-cast v2, LGa/c;

    .line 139
    .line 140
    invoke-direct {p0, v0, v1, v2}, Lcom/apple/android/music/search2/SearchLandingEpoxyController;-><init>(Landroid/content/Context;Lcom/apple/android/music/search2/SearchLandingViewModel;LGa/c;)V

    .line 141
    .line 142
    .line 143
    return-object p0

    .line 144
    :pswitch_3
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 145
    .line 146
    new-instance p0, Lja/E0;

    .line 147
    .line 148
    sget-object v0, Lja/C0;->a:[Lvi/l;

    .line 149
    .line 150
    check-cast v2, Lcom/apple/android/music/AppleMusicApplication;

    .line 151
    .line 152
    sget-object v0, Lja/C0;->b:LN2/c;

    .line 153
    .line 154
    sget-object v3, Lja/C0;->a:[Lvi/l;

    .line 155
    .line 156
    aget-object v1, v3, v1

    .line 157
    .line 158
    invoke-virtual {v0, v2, v1}, LN2/c;->a(Ljava/lang/Object;Lvi/l;)Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    check-cast v0, LK2/i;

    .line 163
    .line 164
    invoke-direct {p0, v0}, Lja/E0;-><init>(LK2/i;)V

    .line 165
    .line 166
    .line 167
    return-object p0

    .line 168
    :pswitch_4
    sget p0, Lcom/apple/android/music/icloud2/fragment/IcloudMemberInviteOptionsFragment;->f:I

    .line 169
    .line 170
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 171
    .line 172
    check-cast v2, Lcom/apple/android/music/icloud2/fragment/IcloudMemberInviteOptionsFragment;

    .line 173
    .line 174
    iget-object v0, v2, Lcom/apple/android/music/icloud2/fragment/IcloudMemberInviteOptionsFragment;->e:Lz0/C0;

    .line 175
    .line 176
    invoke-virtual {v0, p0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 177
    .line 178
    .line 179
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 180
    .line 181
    return-object p0

    .line 182
    :pswitch_5
    sget p0, Lb9/b;->d:I

    .line 183
    .line 184
    check-cast v2, Lb9/b;

    .line 185
    .line 186
    invoke-virtual {v2}, Lb9/b;->x1()V

    .line 187
    .line 188
    .line 189
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 190
    .line 191
    return-object p0

    .line 192
    :pswitch_6
    check-cast v2, Landroidx/lifecycle/CoroutineLiveData;

    .line 193
    .line 194
    invoke-static {v2}, Landroidx/lifecycle/CoroutineLiveData;->a(Landroidx/lifecycle/CoroutineLiveData;)Lkotlin/Unit;

    .line 195
    .line 196
    .line 197
    move-result-object p0

    .line 198
    return-object p0

    .line 199
    :pswitch_7
    check-cast v2, LI/n;

    .line 200
    .line 201
    iput-boolean v1, v2, LI/n;->f:Z

    .line 202
    .line 203
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 204
    .line 205
    return-object p0

    .line 206
    nop

    .line 207
    :pswitch_data_0
    .packed-switch 0x0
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
