.class public final Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$h;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->setPushSetting(Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;ZLoi/l;)V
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
    c = "com.apple.android.music.settings2.model.NotificationsSettingsViewModel$setPushSetting$1"
    f = "NotificationsSettingsViewModel.kt"
    l = {
        0x175
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;

.field public final synthetic c:Z

.field public final synthetic d:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;ZLoi/l;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;",
            "Z",
            "Loi/l<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$h;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$h;->b:Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;

    .line 2
    .line 3
    iput-boolean p2, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$h;->c:Z

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$h;->d:Loi/l;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 2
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
    new-instance p1, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$h;

    .line 2
    .line 3
    iget-boolean v0, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$h;->c:Z

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$h;->d:Loi/l;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$h;->b:Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;

    .line 8
    .line 9
    invoke-direct {p1, p0, v0, v1, p2}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$h;-><init>(Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;ZLoi/l;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$h;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$h;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$h;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$h;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$h;->d:Loi/l;

    .line 6
    .line 7
    iget-boolean v3, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$h;->c:Z

    .line 8
    .line 9
    iget-object v4, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$h;->b:Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;

    .line 10
    .line 11
    const/4 v5, 0x1

    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    if-ne v1, v5, :cond_0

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
    goto :goto_0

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
    :try_start_1
    invoke-virtual {v4}, Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;->getValue()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-static {p1, v3}, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->setNotificationSettingsToServer(Ljava/lang/String;Z)Lzh/m;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    const-string v1, "setNotificationSettingsToServer(...)"

    .line 40
    .line 41
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    iput v5, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$h;->a:I

    .line 45
    .line 46
    invoke-static {p1, p0}, LB3/h;->g(Lzh/m;Lgi/c;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    if-ne p1, v0, :cond_2

    .line 51
    .line 52
    return-object v0

    .line 53
    :cond_2
    :goto_0
    const-string p0, "await(...)"

    .line 54
    .line 55
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    check-cast p1, Lcom/apple/android/music/model/BaseResponse;

    .line 59
    .line 60
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseResponse;->isSuccess()Z

    .line 61
    .line 62
    .line 63
    move-result p0

    .line 64
    if-ne p0, v5, :cond_3

    .line 65
    .line 66
    invoke-static {}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    invoke-virtual {v4}, Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;->getValue()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v4}, Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;->getValue()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    invoke-static {p0, v3}, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->setNotificationChannel(Ljava/lang/String;Z)V

    .line 77
    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_3
    invoke-static {}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    invoke-virtual {v4}, Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;->getValue()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    xor-int/lit8 p0, v3, 0x1

    .line 87
    .line 88
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    invoke-interface {v2, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 93
    .line 94
    .line 95
    goto :goto_1

    .line 96
    :catch_0
    invoke-static {}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    invoke-virtual {v4}, Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;->getValue()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    xor-int/lit8 p0, v3, 0x1

    .line 103
    .line 104
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    invoke-interface {v2, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 112
    .line 113
    return-object p0

    .line 114
    :catch_1
    move-exception p0

    .line 115
    throw p0
.end method
