.class public final synthetic LF7/b;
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
    iput p2, p0, LF7/b;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LF7/b;->b:Ljava/lang/Object;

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
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, LF7/b;->b:Ljava/lang/Object;

    .line 3
    .line 4
    iget p0, p0, LF7/b;->a:I

    .line 5
    .line 6
    packed-switch p0, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    check-cast v1, Lmc/s;

    .line 10
    .line 11
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0, v0}, Landroid/app/Activity;->setResult(I)V

    .line 18
    .line 19
    .line 20
    :cond_0
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    if-eqz p0, :cond_1

    .line 25
    .line 26
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 27
    .line 28
    .line 29
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 30
    .line 31
    return-object p0

    .line 32
    :pswitch_0
    check-cast v1, Llb/b;

    .line 33
    .line 34
    iget-object p0, v1, Llb/b;->c:Lai/t;

    .line 35
    .line 36
    invoke-virtual {p0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    check-cast p0, Lcom/apple/android/music/storeapi/stores/ConfigurationStore;

    .line 41
    .line 42
    return-object p0

    .line 43
    :pswitch_1
    check-cast v1, Loi/a;

    .line 44
    .line 45
    invoke-interface {v1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 49
    .line 50
    return-object p0

    .line 51
    :pswitch_2
    sget p0, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->g:I

    .line 52
    .line 53
    new-instance p0, Lic/b;

    .line 54
    .line 55
    new-instance v0, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;

    .line 56
    .line 57
    check-cast v1, Lcom/apple/android/music/social/fragments/SocialProfileFragment;

    .line 58
    .line 59
    invoke-direct {v0, v1}, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;-><init>(LN8/q;)V

    .line 60
    .line 61
    .line 62
    invoke-direct {p0, v0}, Lic/b;-><init>(Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V

    .line 63
    .line 64
    .line 65
    return-object p0

    .line 66
    :pswitch_3
    sget p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->U:I

    .line 67
    .line 68
    check-cast v1, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;

    .line 69
    .line 70
    invoke-virtual {v1}, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->s1()Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    invoke-virtual {p0, v0}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->setSignOutDialogOpen(Z)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v1}, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->s1()Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    new-instance v0, LF7/c;

    .line 82
    .line 83
    const/4 v2, 0x7

    .line 84
    invoke-direct {v0, v1, v2}, LF7/c;-><init>(Ljava/lang/Object;I)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p0, v0}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->signOut(Loi/a;)V

    .line 88
    .line 89
    .line 90
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 91
    .line 92
    return-object p0

    .line 93
    :pswitch_4
    sget p0, Lcom/apple/android/music/search2/RecentlySearchedFragment;->m0:I

    .line 94
    .line 95
    new-instance p0, Lic/a;

    .line 96
    .line 97
    check-cast v1, Lcom/apple/android/music/search2/RecentlySearchedFragment;

    .line 98
    .line 99
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

    .line 104
    .line 105
    .line 106
    invoke-direct {p0, v0}, Lic/a;-><init>(Landroidx/fragment/app/t;)V

    .line 107
    .line 108
    .line 109
    return-object p0

    .line 110
    :pswitch_5
    sget p0, Lcom/apple/android/music/search/fragments/viewpager/b;->n0:I

    .line 111
    .line 112
    new-instance p0, Lic/a;

    .line 113
    .line 114
    check-cast v1, Lcom/apple/android/music/search/fragments/viewpager/b;

    .line 115
    .line 116
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

    .line 121
    .line 122
    .line 123
    invoke-direct {p0, v0}, Lic/a;-><init>(Landroidx/fragment/app/t;)V

    .line 124
    .line 125
    .line 126
    return-object p0

    .line 127
    :pswitch_6
    const/4 p0, 0x2

    .line 128
    check-cast v1, Ljava/util/List;

    .line 129
    .line 130
    invoke-interface {v1, p0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object p0

    .line 134
    const-string v0, "null cannot be cast to non-null type kotlin.Int"

    .line 135
    .line 136
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    check-cast p0, Ljava/lang/Integer;

    .line 140
    .line 141
    return-object p0

    .line 142
    :pswitch_7
    check-cast v1, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 143
    .line 144
    invoke-static {v1}, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;->p(Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;)LQj/x0;

    .line 145
    .line 146
    .line 147
    move-result-object p0

    .line 148
    return-object p0

    .line 149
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
