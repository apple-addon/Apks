.class public final synthetic LBa/O;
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
    iput p2, p0, LBa/O;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LBa/O;->b:Ljava/lang/Object;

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
    .locals 7

    .line 1
    iget-object v0, p0, LBa/O;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, LBa/O;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast v0, Ll0/t;

    .line 9
    .line 10
    iget-object p0, v0, Ll0/t;->Y:Lp0/p0;

    .line 11
    .line 12
    invoke-virtual {p0}, Lp0/p0;->p()V

    .line 13
    .line 14
    .line 15
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 16
    .line 17
    return-object p0

    .line 18
    :pswitch_0
    check-cast v0, Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment;

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment;->i1()Z

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    if-eqz p0, :cond_0

    .line 25
    .line 26
    invoke-virtual {v0}, Lcom/google/android/material/bottomsheet/c;->dismiss()V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    invoke-static {v0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-static {v0}, LYb/e;->f1(LYb/e;)Landroid/os/Bundle;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    const/4 v4, 0x0

    .line 39
    const/4 v5, 0x0

    .line 40
    const v2, 0x7f0a0a0d

    .line 41
    .line 42
    .line 43
    const/16 v6, 0xc

    .line 44
    .line 45
    invoke-static/range {v1 .. v6}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 46
    .line 47
    .line 48
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 49
    .line 50
    return-object p0

    .line 51
    :pswitch_1
    sget p0, Lcom/apple/android/music/settings2/fragment/AudioQualitySettingsFragment;->f:I

    .line 52
    .line 53
    sget-object p0, Lcom/apple/android/music/settings2/model/a;->WIFI:Lcom/apple/android/music/settings2/model/a;

    .line 54
    .line 55
    check-cast v0, Lcom/apple/android/music/settings2/fragment/AudioQualitySettingsFragment;

    .line 56
    .line 57
    invoke-virtual {v0, p0}, Lcom/apple/android/music/settings2/fragment/AudioQualitySettingsFragment;->s1(Lcom/apple/android/music/settings2/model/a;)V

    .line 58
    .line 59
    .line 60
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 61
    .line 62
    return-object p0

    .line 63
    :pswitch_2
    check-cast v0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 64
    .line 65
    invoke-virtual {v0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->isServiceDownloading()Z

    .line 70
    .line 71
    .line 72
    move-result p0

    .line 73
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    return-object p0

    .line 78
    :pswitch_3
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 79
    .line 80
    check-cast v0, Loi/l;

    .line 81
    .line 82
    invoke-interface {v0, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 86
    .line 87
    return-object p0

    .line 88
    :pswitch_4
    check-cast v0, LWb/s;

    .line 89
    .line 90
    iget-object p0, v0, LWb/s;->a:Lz0/C0;

    .line 91
    .line 92
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    check-cast p0, Ljava/lang/Integer;

    .line 97
    .line 98
    return-object p0

    .line 99
    :pswitch_5
    const p0, 0x7f0a0056

    .line 100
    .line 101
    .line 102
    const/4 v1, 0x0

    .line 103
    check-cast v0, Landroid/content/Context;

    .line 104
    .line 105
    const/4 v2, 0x6

    .line 106
    invoke-static {v0, p0, v1, v2}, LM9/p;->d(Landroid/content/Context;ILandroid/os/Bundle;I)V

    .line 107
    .line 108
    .line 109
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 110
    .line 111
    return-object p0

    .line 112
    nop

    .line 113
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
