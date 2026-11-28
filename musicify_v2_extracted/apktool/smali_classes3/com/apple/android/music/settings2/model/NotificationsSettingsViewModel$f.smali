.class public final Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$f;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->loadPushSettings()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.settings2.model.NotificationsSettingsViewModel$loadPushSettings$1"
    f = "NotificationsSettingsViewModel.kt"
    l = {
        0xaf,
        0xb9
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$f;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$f;->b:Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p1, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$f;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$f;->b:Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$f;-><init>(Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$f;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$f;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$f;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$f;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$f;->b:Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x2

    .line 9
    const/4 v5, 0x1

    .line 10
    if-eqz v1, :cond_2

    .line 11
    .line 12
    if-eq v1, v5, :cond_1

    .line 13
    .line 14
    if-ne v1, v4, :cond_0

    .line 15
    .line 16
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    .line 18
    .line 19
    goto :goto_2

    .line 20
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 21
    .line 22
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 23
    .line 24
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p0

    .line 28
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    sget-object p1, LNj/Y;->a:LXj/c;

    .line 36
    .line 37
    sget-object p1, LXj/b;->b:LXj/b;

    .line 38
    .line 39
    new-instance v1, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$f$a;

    .line 40
    .line 41
    invoke-direct {v1, v2, v3}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$f$a;-><init>(Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 42
    .line 43
    .line 44
    iput v5, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$f;->a:I

    .line 45
    .line 46
    invoke-static {p1, v1, p0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    if-ne p1, v0, :cond_3

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_3
    :goto_0
    check-cast p1, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$b;

    .line 54
    .line 55
    invoke-static {v2}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->access$get_state$p(Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;)LQj/j0;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    :cond_4
    invoke-interface {v1}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v5

    .line 63
    move-object v6, v5

    .line 64
    check-cast v6, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;

    .line 65
    .line 66
    iget-boolean v8, p1, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$b;->a:Z

    .line 67
    .line 68
    iget-boolean v10, p1, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$b;->c:Z

    .line 69
    .line 70
    const/4 v11, 0x0

    .line 71
    const/4 v7, 0x0

    .line 72
    iget-boolean v9, p1, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$b;->b:Z

    .line 73
    .line 74
    const/16 v12, 0x63

    .line 75
    .line 76
    invoke-static/range {v6 .. v12}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;->a(Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;ZZZZZI)Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;

    .line 77
    .line 78
    .line 79
    move-result-object v6

    .line 80
    invoke-interface {v1, v5, v6}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v5

    .line 84
    if-eqz v5, :cond_4

    .line 85
    .line 86
    :try_start_1
    invoke-static {}, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->getNotificationSettingsFromServer()Lzh/m;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    const-string v1, "getNotificationSettingsFromServer(...)"

    .line 91
    .line 92
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    iput v4, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$f;->a:I

    .line 96
    .line 97
    invoke-static {p1, p0}, LB3/h;->g(Lzh/m;Lgi/c;)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    if-ne p1, v0, :cond_5

    .line 102
    .line 103
    :goto_1
    return-object v0

    .line 104
    :cond_5
    :goto_2
    check-cast p1, Lcom/apple/android/music/model/AccountNotificationsStateResponse;
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 105
    .line 106
    move-object v3, p1

    .line 107
    goto :goto_3

    .line 108
    :catch_0
    invoke-static {}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    :goto_3
    invoke-static {v2}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->access$get_state$p(Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;)LQj/j0;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    :cond_6
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    move-object v4, p1

    .line 120
    check-cast v4, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;

    .line 121
    .line 122
    if-eqz v3, :cond_7

    .line 123
    .line 124
    sget-object v0, Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;->NOTIFICATION_SETTING_ARTISTS_SHOWS:Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;

    .line 125
    .line 126
    invoke-virtual {v3, v0}, Lcom/apple/android/music/model/AccountNotificationsStateResponse;->getSettingByType(Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;)Lcom/apple/android/music/model/PushNotificationSetting;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    if-eqz v0, :cond_7

    .line 131
    .line 132
    invoke-virtual {v0}, Lcom/apple/android/music/model/PushNotificationSetting;->getIsEnabled()Ljava/lang/Boolean;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    if-eqz v0, :cond_7

    .line 137
    .line 138
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 139
    .line 140
    .line 141
    move-result v0

    .line 142
    :goto_4
    move v6, v0

    .line 143
    goto :goto_5

    .line 144
    :cond_7
    iget-boolean v0, v4, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;->c:Z

    .line 145
    .line 146
    goto :goto_4

    .line 147
    :goto_5
    if-eqz v3, :cond_8

    .line 148
    .line 149
    sget-object v0, Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;->NOTIFICATION_SETTING_CONCERTS:Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;

    .line 150
    .line 151
    invoke-virtual {v3, v0}, Lcom/apple/android/music/model/AccountNotificationsStateResponse;->getSettingByType(Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;)Lcom/apple/android/music/model/PushNotificationSetting;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    if-eqz v0, :cond_8

    .line 156
    .line 157
    invoke-virtual {v0}, Lcom/apple/android/music/model/PushNotificationSetting;->getIsEnabled()Ljava/lang/Boolean;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    if-eqz v0, :cond_8

    .line 162
    .line 163
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 164
    .line 165
    .line 166
    move-result v0

    .line 167
    :goto_6
    move v7, v0

    .line 168
    goto :goto_7

    .line 169
    :cond_8
    iget-boolean v0, v4, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;->d:Z

    .line 170
    .line 171
    goto :goto_6

    .line 172
    :goto_7
    if-eqz v3, :cond_9

    .line 173
    .line 174
    sget-object v0, Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;->NOTIFICATION_SETTING_FRIENDS:Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;

    .line 175
    .line 176
    invoke-virtual {v3, v0}, Lcom/apple/android/music/model/AccountNotificationsStateResponse;->getSettingByType(Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;)Lcom/apple/android/music/model/PushNotificationSetting;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    if-eqz v0, :cond_9

    .line 181
    .line 182
    invoke-virtual {v0}, Lcom/apple/android/music/model/PushNotificationSetting;->getIsEnabled()Ljava/lang/Boolean;

    .line 183
    .line 184
    .line 185
    move-result-object v0

    .line 186
    if-eqz v0, :cond_9

    .line 187
    .line 188
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 189
    .line 190
    .line 191
    move-result v0

    .line 192
    :goto_8
    move v8, v0

    .line 193
    goto :goto_9

    .line 194
    :cond_9
    iget-boolean v0, v4, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;->e:Z

    .line 195
    .line 196
    goto :goto_8

    .line 197
    :goto_9
    const/4 v5, 0x0

    .line 198
    const/4 v9, 0x0

    .line 199
    const/16 v10, 0x62

    .line 200
    .line 201
    invoke-static/range {v4 .. v10}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;->a(Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;ZZZZZI)Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;

    .line 202
    .line 203
    .line 204
    move-result-object v0

    .line 205
    invoke-interface {p0, p1, v0}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 206
    .line 207
    .line 208
    move-result p1

    .line 209
    if-eqz p1, :cond_6

    .line 210
    .line 211
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 212
    .line 213
    return-object p0

    .line 214
    :catch_1
    move-exception v0

    .line 215
    move-object p0, v0

    .line 216
    throw p0
.end method
