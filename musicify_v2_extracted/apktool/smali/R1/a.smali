.class public final synthetic LR1/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LR1/a;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LR1/a;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 11

    .line 1
    const/4 v0, 0x0

    .line 2
    iget v1, p0, LR1/a;->a:I

    .line 3
    .line 4
    packed-switch v1, :pswitch_data_0

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, LR1/a;->b:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast p0, Lcom/apple/android/music/replay/ReplayFragment;

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/replay/ReplayFragment;->e1()V

    .line 12
    .line 13
    .line 14
    invoke-static {p0}, Lcom/apple/android/music/utils/ExtensionsKt;->w(Landroidx/fragment/app/DialogFragment;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :pswitch_0
    iget-object p0, p0, LR1/a;->b:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast p0, Lv0/f;

    .line 21
    .line 22
    invoke-static {p0}, Lv0/f;->a(Lv0/f;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :pswitch_1
    iget-object p0, p0, LR1/a;->b:Ljava/lang/Object;

    .line 27
    .line 28
    move-object v1, p0

    .line 29
    check-cast v1, Lo6/e;

    .line 30
    .line 31
    const-string p0, "this$0"

    .line 32
    .line 33
    invoke-static {v1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    monitor-enter v1

    .line 37
    :try_start_0
    iget-object p0, v1, Lo6/e;->d:Ljava/util/ArrayList;

    .line 38
    .line 39
    invoke-static {p0, v0}, Ljava/util/Collections;->fill(Ljava/util/List;Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 40
    .line 41
    .line 42
    monitor-exit v1

    .line 43
    return-void

    .line 44
    :catchall_0
    move-exception v0

    .line 45
    move-object p0, v0

    .line 46
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 47
    throw p0

    .line 48
    :pswitch_2
    iget-object p0, p0, LR1/a;->b:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast p0, Lcom/apple/android/music/model/notifications/CloudPayload;

    .line 51
    .line 52
    invoke-static {p0}, Lcom/apple/android/music/pushnotifications/controllers/PushNotificationsService;->e(Lcom/apple/android/music/model/notifications/CloudPayload;)V

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    :pswitch_3
    sget-object v0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->t0:Ljava/lang/String;

    .line 57
    .line 58
    iget-object p0, p0, LR1/a;->b:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;

    .line 61
    .line 62
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->O1()V

    .line 63
    .line 64
    .line 65
    return-void

    .line 66
    :pswitch_4
    iget-object p0, p0, LR1/a;->b:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast p0, Lcom/apple/android/music/mli/MLIFragment;

    .line 69
    .line 70
    invoke-virtual {p0}, Lcom/apple/android/music/mli/MLIFragment;->e1()V

    .line 71
    .line 72
    .line 73
    invoke-static {p0}, Lcom/apple/android/music/utils/ExtensionsKt;->w(Landroidx/fragment/app/DialogFragment;)V

    .line 74
    .line 75
    .line 76
    sget-object v1, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 77
    .line 78
    invoke-static {p0, v0}, Lcom/apple/android/music/metrics/c;->i(Ljava/lang/Object;Ljava/util/Map;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p0}, Lcom/apple/android/music/mli/MLIFragment;->d1()Lcom/apple/android/music/mli/MLIViewModel;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    invoke-virtual {v1}, Lcom/apple/android/music/mli/MLIViewModel;->getSessionId()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    if-eqz v1, :cond_1

    .line 90
    .line 91
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    instance-of v3, v2, Lcom/apple/android/music/mli/MLIViewModel$a;

    .line 96
    .line 97
    if-eqz v3, :cond_0

    .line 98
    .line 99
    check-cast v2, Lcom/apple/android/music/mli/MLIViewModel$a;

    .line 100
    .line 101
    goto :goto_0

    .line 102
    :cond_0
    move-object v2, v0

    .line 103
    :goto_0
    if-eqz v2, :cond_1

    .line 104
    .line 105
    invoke-virtual {p0}, Lcom/apple/android/music/mli/MLIFragment;->d1()Lcom/apple/android/music/mli/MLIViewModel;

    .line 106
    .line 107
    .line 108
    move-result-object v3

    .line 109
    invoke-virtual {v3, v1, v2}, Lcom/apple/android/music/mli/MLIViewModel;->startProgressBanner(Ljava/lang/String;Lcom/apple/android/music/mli/MLIViewModel$a;)V

    .line 110
    .line 111
    .line 112
    new-instance v4, Lcom/apple/android/music/navigation/deeplink/b;

    .line 113
    .line 114
    sget-object v7, Lcom/apple/android/music/common/z;->LIBRARY:Lcom/apple/android/music/common/z;

    .line 115
    .line 116
    const/4 v6, 0x0

    .line 117
    const/16 v10, 0x1a

    .line 118
    .line 119
    const v5, 0x7f0a0088

    .line 120
    .line 121
    .line 122
    const/4 v8, 0x0

    .line 123
    const/4 v9, 0x0

    .line 124
    invoke-direct/range {v4 .. v10}, Lcom/apple/android/music/navigation/deeplink/b;-><init>(ILandroid/os/Bundle;Lcom/apple/android/music/common/z;LO4/L;ZI)V

    .line 125
    .line 126
    .line 127
    sget-object v1, LM9/p;->f:LPj/c;

    .line 128
    .line 129
    invoke-interface {v1, v4}, LPj/w;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 133
    .line 134
    .line 135
    move-result-object p0

    .line 136
    if-eqz p0, :cond_1

    .line 137
    .line 138
    const v1, 0x7f0a0087

    .line 139
    .line 140
    .line 141
    const/4 v2, 0x6

    .line 142
    invoke-static {p0, v1, v0, v2}, LM9/p;->d(Landroid/content/Context;ILandroid/os/Bundle;I)V

    .line 143
    .line 144
    .line 145
    :cond_1
    return-void

    .line 146
    :pswitch_5
    iget-object p0, p0, LR1/a;->b:Ljava/lang/Object;

    .line 147
    .line 148
    check-cast p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    .line 149
    .line 150
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->h0:Lcom/google/android/material/appbar/AppBarLayout;

    .line 151
    .line 152
    if-eqz p0, :cond_2

    .line 153
    .line 154
    const/4 v0, 0x1

    .line 155
    invoke-virtual {p0, v0, v0, v0}, Lcom/google/android/material/appbar/AppBarLayout;->f(ZZZ)V

    .line 156
    .line 157
    .line 158
    :cond_2
    return-void

    .line 159
    :pswitch_6
    iget-object p0, p0, LR1/a;->b:Ljava/lang/Object;

    .line 160
    .line 161
    check-cast p0, LR1/b$p;

    .line 162
    .line 163
    invoke-virtual {p0}, LR1/b$p;->invoke()Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    return-void

    .line 167
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
