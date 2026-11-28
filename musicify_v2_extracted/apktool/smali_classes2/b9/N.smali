.class public final synthetic Lb9/N;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lb9/N;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lb9/N;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lb9/N;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 10

    .line 1
    iget-object v0, p0, Lb9/N;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, Lb9/N;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, Lb9/N;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast v1, LT0/o;

    .line 11
    .line 12
    const/4 p0, 0x0

    .line 13
    invoke-interface {v1, p0}, LT0/o;->x(Z)V

    .line 14
    .line 15
    .line 16
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->e:Ljava/util/HashMap;

    .line 17
    .line 18
    move-object v1, v0

    .line 19
    check-cast v1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 20
    .line 21
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->A1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getEditState()LQj/x0;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-interface {p0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;->REFINING:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 34
    .line 35
    if-eq p0, v0, :cond_0

    .line 36
    .line 37
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->A1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-static {v1}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    invoke-virtual {p0, v0, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->startAddMusicMode(Landroid/os/Bundle;LO4/w;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->D1()V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v1}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    sget-object p0, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 60
    .line 61
    sget-object v2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 62
    .line 63
    sget-object v5, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->SELECT:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 64
    .line 65
    const-string v6, "addMusic"

    .line 66
    .line 67
    const/4 v9, 0x0

    .line 68
    const/4 v7, 0x0

    .line 69
    const/4 v8, 0x0

    .line 70
    move-object v4, v2

    .line 71
    invoke-static/range {v3 .. v9}, Lcom/apple/android/music/metrics/b;->t(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V

    .line 72
    .line 73
    .line 74
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->ADD:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 75
    .line 76
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->getMetricPageId()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v5

    .line 80
    const/4 v6, 0x0

    .line 81
    const/4 v7, 0x0

    .line 82
    const/4 v4, 0x0

    .line 83
    const/16 v8, 0x1ec

    .line 84
    .line 85
    invoke-static/range {v1 .. v8}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->C1(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/HashMap;I)V

    .line 86
    .line 87
    .line 88
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 89
    .line 90
    return-object p0

    .line 91
    :pswitch_0
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->g:Ljava/util/HashMap;

    .line 92
    .line 93
    check-cast v1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;

    .line 94
    .line 95
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->x1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    check-cast v0, Lz0/t0;

    .line 100
    .line 101
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    check-cast v0, Ljava/lang/String;

    .line 106
    .line 107
    invoke-virtual {p0, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->playlistDescriptionUpdated(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->onBackPressed()Z

    .line 111
    .line 112
    .line 113
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 114
    .line 115
    return-object p0

    .line 116
    :pswitch_1
    check-cast v1, LS/u1;

    .line 117
    .line 118
    check-cast v0, Lcom/apple/android/music/model/Link;

    .line 119
    .line 120
    invoke-virtual {v1, v0}, LS/u1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 124
    .line 125
    return-object p0

    .line 126
    :pswitch_2
    sget p0, Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment;->f:I

    .line 127
    .line 128
    check-cast v0, Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment$a;

    .line 129
    .line 130
    iget-object p0, v0, Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment$a;->a:Ljava/lang/String;

    .line 131
    .line 132
    const/4 v0, 0x1

    .line 133
    check-cast v1, Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment;

    .line 134
    .line 135
    invoke-virtual {v1, p0, v0}, Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment;->x1(Ljava/lang/String;Z)V

    .line 136
    .line 137
    .line 138
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 139
    .line 140
    return-object p0

    .line 141
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
