.class public final synthetic LBa/K;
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
    iput p2, p0, LBa/K;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LBa/K;->b:Ljava/lang/Object;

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
    iget-object v0, p0, LBa/K;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, LBa/K;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast v0, Ljava/lang/Exception;

    .line 9
    .line 10
    invoke-static {v0}, Lcom/apple/android/music/profiles2/GenericProfileViewModel;->e(Ljava/lang/Exception;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0

    .line 15
    :pswitch_0
    check-cast v0, Ll0/t;

    .line 16
    .line 17
    iget-object p0, v0, Ll0/t;->Y:Lp0/p0;

    .line 18
    .line 19
    invoke-virtual {p0}, Lp0/p0;->f()V

    .line 20
    .line 21
    .line 22
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 23
    .line 24
    return-object p0

    .line 25
    :pswitch_1
    sget p0, Lcom/apple/android/music/social/fragments/SocialProfileRoomFragment;->c:I

    .line 26
    .line 27
    check-cast v0, Lcom/apple/android/music/social/fragments/SocialProfileRoomFragment;

    .line 28
    .line 29
    invoke-virtual {v0}, Lcom/apple/android/music/social/fragments/SocialProfileRoomFragment;->t1()Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-virtual {p0}, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->loadMore()V

    .line 34
    .line 35
    .line 36
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 37
    .line 38
    return-object p0

    .line 39
    :pswitch_2
    sget p0, Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment;->c:I

    .line 40
    .line 41
    new-instance p0, Landroid/content/Intent;

    .line 42
    .line 43
    const v1, 0x7f140644

    .line 44
    .line 45
    .line 46
    check-cast v0, Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment;

    .line 47
    .line 48
    invoke-virtual {v0, v1}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    const-string v2, "getString(...)"

    .line 53
    .line 54
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    invoke-static {v1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    const-string v2, "android.intent.action.VIEW"

    .line 62
    .line 63
    invoke-direct {p0, v2, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 64
    .line 65
    .line 66
    :try_start_0
    invoke-virtual {v0, p0}, Landroidx/fragment/app/o;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catch Landroid/content/ActivityNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 67
    .line 68
    .line 69
    :catch_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 70
    .line 71
    return-object p0

    .line 72
    :pswitch_3
    check-cast v0, Lcom/apple/android/music/radio2/RadioViewModel;

    .line 73
    .line 74
    invoke-static {v0}, Lcom/apple/android/music/radio2/RadioViewModel;->k(Lcom/apple/android/music/radio2/RadioViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    return-object p0

    .line 79
    :pswitch_4
    check-cast v0, Lcom/apple/android/music/player2/FullScreenVideoActivity;

    .line 80
    .line 81
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    .line 82
    .line 83
    .line 84
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 85
    .line 86
    return-object p0

    .line 87
    :pswitch_5
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;

    .line 88
    .line 89
    iget-object p0, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->d:LSb/s1;

    .line 90
    .line 91
    if-eqz p0, :cond_0

    .line 92
    .line 93
    const/4 v0, 0x3

    .line 94
    const/4 v1, 0x0

    .line 95
    invoke-static {p0, v1, v0}, LSb/m1;->a(LSb/m1;Ljava/lang/String;I)V

    .line 96
    .line 97
    .line 98
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 99
    .line 100
    return-object p0

    .line 101
    :pswitch_6
    check-cast v0, LX/U;

    .line 102
    .line 103
    invoke-virtual {v0}, LX/U;->o()I

    .line 104
    .line 105
    .line 106
    move-result p0

    .line 107
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    return-object p0

    .line 112
    :pswitch_7
    check-cast v0, LV/Z;

    .line 113
    .line 114
    invoke-virtual {v0}, LV/Z;->g()I

    .line 115
    .line 116
    .line 117
    move-result p0

    .line 118
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    return-object p0

    .line 123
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
