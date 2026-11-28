.class public final Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;
.super Landroidx/lifecycle/AndroidViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$b;,
        Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$c;,
        Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0008\t\u0008\u0007\u0018\u0000 >2\u00020\u0001:\u0003?@AB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J#\u0010\r\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u000b2\u000e\u0008\u0002\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\u00060\t\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0008J\u000f\u0010\u0011\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0008J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0008J\u000f\u0010\u0018\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\u0012J\u000f\u0010\u0019\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008\u0019\u0010\u0012J3\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u00102\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00060\u001dH\u0002\u00a2\u0006\u0004\u0008\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008!\u0010\"R\u0017\u0010$\u001a\u00020#8\u0006\u00a2\u0006\u000c\n\u0004\u0008$\u0010%\u001a\u0004\u0008&\u0010\'R\u001c\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010)0(8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008*\u0010+R\u001f\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010)0,8\u0006\u00a2\u0006\u000c\n\u0004\u0008-\u0010.\u001a\u0004\u0008/\u00100R\u001a\u00102\u001a\u0008\u0012\u0004\u0012\u0002010(8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00082\u0010+R\u001d\u00103\u001a\u0008\u0012\u0004\u0012\u0002010,8\u0006\u00a2\u0006\u000c\n\u0004\u00083\u0010.\u001a\u0004\u00084\u00100R\u0016\u00105\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00085\u00106R\u0016\u00107\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00087\u00106R \u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u000209088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008:\u0010;R\u0018\u0010<\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008<\u0010=\u00a8\u0006B"
    }
    d2 = {
        "Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;",
        "Landroidx/lifecycle/AndroidViewModel;",
        "Landroid/app/Application;",
        "application",
        "<init>",
        "(Landroid/app/Application;)V",
        "",
        "loadOnStart",
        "()V",
        "Lkotlin/Function0;",
        "onOpenDeviceNotificationSettings",
        "",
        "Lcom/apple/android/music/settings2/model/b;",
        "getPreferenceItems",
        "(Loi/a;)Ljava/util/List;",
        "refreshDeviceNotificationsState",
        "",
        "areDeviceNotificationsEnabled",
        "()Z",
        "loadPushSettings",
        "Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$b;",
        "readCachedPushSettings",
        "()Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$b;",
        "loadRenewalReceiptsSetting",
        "isSocialAvailable",
        "isInvoiceSettingsEnabled",
        "Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;",
        "type",
        "enabled",
        "Lkotlin/Function1;",
        "applyToState",
        "setPushSetting",
        "(Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;ZLoi/l;)V",
        "setRenewalReceiptsEnabled",
        "(Z)V",
        "Lja/E0;",
        "settingsManager",
        "Lja/E0;",
        "getSettingsManager",
        "()Lja/E0;",
        "LQj/j0;",
        "LO2/e;",
        "_preferencesStateFlow",
        "LQj/j0;",
        "LQj/x0;",
        "preferencesStateFlow",
        "LQj/x0;",
        "getPreferencesStateFlow",
        "()LQj/x0;",
        "Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;",
        "_state",
        "state",
        "getState",
        "isInvoiceSeenByUser",
        "Z",
        "hasLoadedServerState",
        "",
        "LNj/r0;",
        "pushSettingJobs",
        "Ljava/util/Map;",
        "renewalReceiptsJob",
        "LNj/r0;",
        "Companion",
        "d",
        "b",
        "c",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I = 0x8

.field public static final Companion:Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$c;

.field private static final TAG:Ljava/lang/String; = "NotificationsSettingsViewModel"


# instance fields
.field private final _preferencesStateFlow:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "LO2/e;",
            ">;"
        }
    .end annotation
.end field

.field private final _state:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;",
            ">;"
        }
    .end annotation
.end field

.field private volatile hasLoadedServerState:Z

.field private volatile isInvoiceSeenByUser:Z

.field private final preferencesStateFlow:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "LO2/e;",
            ">;"
        }
    .end annotation
.end field

.field private final pushSettingJobs:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;",
            "LNj/r0;",
            ">;"
        }
    .end annotation
.end field

.field private renewalReceiptsJob:LNj/r0;

.field private final settingsManager:Lja/E0;

.field private final state:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$c;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->Companion:Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$c;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/app/Application;)V
    .locals 3

    .line 1
    const-string v0, "application"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1}, Landroidx/lifecycle/AndroidViewModel;-><init>(Landroid/app/Application;)V

    .line 7
    .line 8
    .line 9
    check-cast p1, Lcom/apple/android/music/AppleMusicApplication;

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/android/music/AppleMusicApplication;->e()Lja/E0;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iput-object p1, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->settingsManager:Lja/E0;

    .line 16
    .line 17
    const/4 p1, 0x0

    .line 18
    invoke-static {p1}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iput-object v0, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->_preferencesStateFlow:LQj/j0;

    .line 23
    .line 24
    invoke-static {v0}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iput-object v0, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->preferencesStateFlow:LQj/x0;

    .line 29
    .line 30
    new-instance v0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;

    .line 31
    .line 32
    invoke-direct {p0}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->areDeviceNotificationsEnabled()Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    const/16 v2, 0x7d

    .line 37
    .line 38
    invoke-direct {v0, v1, v2}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;-><init>(ZI)V

    .line 39
    .line 40
    .line 41
    invoke-static {v0}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    iput-object v0, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->_state:LQj/j0;

    .line 46
    .line 47
    invoke-static {v0}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    iput-object v0, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->state:LQj/x0;

    .line 52
    .line 53
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 54
    .line 55
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 56
    .line 57
    .line 58
    iput-object v0, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->pushSettingJobs:Ljava/util/Map;

    .line 59
    .line 60
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    new-instance v1, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$a;

    .line 65
    .line 66
    invoke-direct {v1, p0, p1}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$a;-><init>(Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 67
    .line 68
    .line 69
    const/4 p0, 0x3

    .line 70
    invoke-static {v0, p1, p1, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 71
    .line 72
    .line 73
    return-void
.end method

.method public static synthetic a(Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;Z)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->getPreferenceItems$lambda$8$lambda$7(Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;Z)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$get_preferencesStateFlow$p(Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;)LQj/j0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->_preferencesStateFlow:LQj/j0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$get_state$p(Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;)LQj/j0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->_state:LQj/j0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$isInvoiceSeenByUser$p(Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->isInvoiceSeenByUser:Z

    .line 2
    .line 3
    return p0
.end method

.method public static final synthetic access$readCachedPushSettings(Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;)Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$b;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->readCachedPushSettings()Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$setInvoiceSeenByUser$p(Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->isInvoiceSeenByUser:Z

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$setRenewalReceiptsEnabled(Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->setRenewalReceiptsEnabled(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final areDeviceNotificationsEnabled()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-class v0, Landroid/app/NotificationManager;

    .line 10
    .line 11
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, Landroid/app/NotificationManager;

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    if-nez p0, :cond_0

    .line 19
    .line 20
    return v0

    .line 21
    :cond_0
    invoke-virtual {p0}, Landroid/app/NotificationManager;->areNotificationsEnabled()Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_5

    .line 26
    .line 27
    invoke-virtual {p0}, Landroid/app/NotificationManager;->getNotificationChannels()Ljava/util/List;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    if-nez p0, :cond_1

    .line 32
    .line 33
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 34
    .line 35
    :cond_1
    check-cast p0, Ljava/lang/Iterable;

    .line 36
    .line 37
    instance-of v1, p0, Ljava/util/Collection;

    .line 38
    .line 39
    if-eqz v1, :cond_2

    .line 40
    .line 41
    move-object v1, p0

    .line 42
    check-cast v1, Ljava/util/Collection;

    .line 43
    .line 44
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    if-eqz v1, :cond_2

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_2
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    :cond_3
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    if-eqz v1, :cond_4

    .line 60
    .line 61
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    check-cast v1, Landroid/app/NotificationChannel;

    .line 66
    .line 67
    if-eqz v1, :cond_3

    .line 68
    .line 69
    invoke-virtual {v1}, Landroid/app/NotificationChannel;->getImportance()I

    .line 70
    .line 71
    .line 72
    move-result v1

    .line 73
    if-nez v1, :cond_3

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_4
    :goto_0
    return v0

    .line 77
    :cond_5
    :goto_1
    const/4 p0, 0x0

    .line 78
    return p0
.end method

.method public static synthetic b(Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;Z)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->getPreferenceItems$lambda$11$lambda$10(Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;Z)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;Z)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->getPreferenceItems$lambda$5(Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;Z)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;Z)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->getPreferenceItems$lambda$8(Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;Z)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic e()Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->getPreferenceItems$lambda$2()Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic f(Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;Z)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->getPreferenceItems$lambda$11(Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;Z)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic g(Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;Z)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->getPreferenceItems$lambda$5$lambda$4(Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;Z)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic getPreferenceItems$default(Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;Loi/a;ILjava/lang/Object;)Ljava/util/List;
    .locals 0

    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    new-instance p1, LSa/K;

    .line 6
    .line 7
    const/4 p2, 0x0

    .line 8
    invoke-direct {p1, p2}, LSa/K;-><init>(I)V

    .line 9
    .line 10
    .line 11
    :cond_0
    invoke-virtual {p0, p1}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->getPreferenceItems(Loi/a;)Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method private static final getPreferenceItems$lambda$11(Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;Z)Lkotlin/Unit;
    .locals 3

    .line 1
    sget-object v0, Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;->NOTIFICATION_SETTING_FRIENDS:Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;

    .line 2
    .line 3
    new-instance v1, LSa/J;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v1, p0, v2}, LSa/J;-><init>(Ljava/lang/Object;I)V

    .line 7
    .line 8
    .line 9
    invoke-direct {p0, v0, p1, v1}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->setPushSetting(Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;ZLoi/l;)V

    .line 10
    .line 11
    .line 12
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 13
    .line 14
    return-object p0
.end method

.method private static final getPreferenceItems$lambda$11$lambda$10(Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;Z)Lkotlin/Unit;
    .locals 8

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->_state:LQj/j0;

    .line 2
    .line 3
    :goto_0
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    move-object v1, v0

    .line 8
    check-cast v1, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;

    .line 9
    .line 10
    const/4 v4, 0x0

    .line 11
    const/4 v6, 0x0

    .line 12
    const/4 v2, 0x0

    .line 13
    const/4 v3, 0x0

    .line 14
    const/16 v7, 0x6f

    .line 15
    .line 16
    move v5, p1

    .line 17
    invoke-static/range {v1 .. v7}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;->a(Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;ZZZZZI)Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-interface {p0, v0, p1}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_0

    .line 26
    .line 27
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 28
    .line 29
    return-object p0

    .line 30
    :cond_0
    move p1, v5

    .line 31
    goto :goto_0
.end method

.method private static final getPreferenceItems$lambda$2()Lkotlin/Unit;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object v0
.end method

.method private static final getPreferenceItems$lambda$5(Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;Z)Lkotlin/Unit;
    .locals 3

    .line 1
    sget-object v0, Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;->NOTIFICATION_SETTING_ARTISTS_SHOWS:Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;

    .line 2
    .line 3
    new-instance v1, LO4/D;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    invoke-direct {v1, p0, v2}, LO4/D;-><init>(Ljava/lang/Object;I)V

    .line 7
    .line 8
    .line 9
    invoke-direct {p0, v0, p1, v1}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->setPushSetting(Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;ZLoi/l;)V

    .line 10
    .line 11
    .line 12
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 13
    .line 14
    return-object p0
.end method

.method private static final getPreferenceItems$lambda$5$lambda$4(Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;Z)Lkotlin/Unit;
    .locals 8

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->_state:LQj/j0;

    .line 2
    .line 3
    :goto_0
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    move-object v1, v0

    .line 8
    check-cast v1, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;

    .line 9
    .line 10
    const/4 v5, 0x0

    .line 11
    const/4 v6, 0x0

    .line 12
    const/4 v2, 0x0

    .line 13
    const/4 v4, 0x0

    .line 14
    const/16 v7, 0x7b

    .line 15
    .line 16
    move v3, p1

    .line 17
    invoke-static/range {v1 .. v7}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;->a(Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;ZZZZZI)Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-interface {p0, v0, p1}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_0

    .line 26
    .line 27
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 28
    .line 29
    return-object p0

    .line 30
    :cond_0
    move p1, v3

    .line 31
    goto :goto_0
.end method

.method private static final getPreferenceItems$lambda$8(Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;Z)Lkotlin/Unit;
    .locals 3

    .line 1
    sget-object v0, Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;->NOTIFICATION_SETTING_CONCERTS:Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;

    .line 2
    .line 3
    new-instance v1, LF7/r;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    invoke-direct {v1, p0, v2}, LF7/r;-><init>(Ljava/lang/Object;I)V

    .line 7
    .line 8
    .line 9
    invoke-direct {p0, v0, p1, v1}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->setPushSetting(Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;ZLoi/l;)V

    .line 10
    .line 11
    .line 12
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 13
    .line 14
    return-object p0
.end method

.method private static final getPreferenceItems$lambda$8$lambda$7(Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;Z)Lkotlin/Unit;
    .locals 8

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->_state:LQj/j0;

    .line 2
    .line 3
    :goto_0
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    move-object v1, v0

    .line 8
    check-cast v1, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;

    .line 9
    .line 10
    const/4 v5, 0x0

    .line 11
    const/4 v6, 0x0

    .line 12
    const/4 v2, 0x0

    .line 13
    const/4 v3, 0x0

    .line 14
    const/16 v7, 0x77

    .line 15
    .line 16
    move v4, p1

    .line 17
    invoke-static/range {v1 .. v7}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;->a(Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;ZZZZZI)Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-interface {p0, v0, p1}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_0

    .line 26
    .line 27
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 28
    .line 29
    return-object p0

    .line 30
    :cond_0
    move p1, v4

    .line 31
    goto :goto_0
.end method

.method private final isInvoiceSettingsEnabled()Z
    .locals 0

    .line 1
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/BagConfig;->isInvoiceSettingsEnabled()Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return p0

    .line 16
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 17
    return p0
.end method

.method private final isSocialAvailable()Z
    .locals 1

    .line 1
    invoke-static {}, Lja/T0;->b()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lja/T0;->d()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 18
    .line 19
    .line 20
    invoke-static {}, LXa/c;->e()Z

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    if-eqz p0, :cond_0

    .line 25
    .line 26
    const/4 p0, 0x1

    .line 27
    return p0

    .line 28
    :cond_0
    const/4 p0, 0x0

    .line 29
    return p0
.end method

.method private final loadPushSettings()V
    .locals 3

    .line 1
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$f;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$f;-><init>(Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x3

    .line 12
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method private final loadRenewalReceiptsSetting()V
    .locals 3

    .line 1
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$g;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$g;-><init>(Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x3

    .line 12
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method private final readCachedPushSettings()Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$b;
    .locals 5

    .line 1
    new-instance v0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$b;

    .line 2
    .line 3
    invoke-static {}, Lja/t0;->a()Lja/E0;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    sget-boolean v2, Lja/t0;->k:Z

    .line 8
    .line 9
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    sget-object v3, Lja/t0;->j:LO2/e$a;

    .line 14
    .line 15
    invoke-virtual {v1, v3, v2}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Ljava/lang/Boolean;

    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->settingsManager:Lja/E0;

    .line 26
    .line 27
    sget-object v2, Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;->NOTIFICATION_SETTING_CONCERTS:Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;

    .line 28
    .line 29
    invoke-virtual {v2}, Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;->getValue()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    const-string v3, "getValue(...)"

    .line 34
    .line 35
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    invoke-static {v2}, LO2/h;->a(Ljava/lang/String;)LO2/e$a;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 43
    .line 44
    invoke-virtual {p0, v2, v3}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    check-cast p0, Ljava/lang/Boolean;

    .line 49
    .line 50
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 51
    .line 52
    .line 53
    move-result p0

    .line 54
    invoke-static {}, Lja/t0;->a()Lja/E0;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    sget-boolean v3, Lja/t0;->m:Z

    .line 59
    .line 60
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    sget-object v4, Lja/t0;->l:LO2/e$a;

    .line 65
    .line 66
    invoke-virtual {v2, v4, v3}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    check-cast v2, Ljava/lang/Boolean;

    .line 71
    .line 72
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 73
    .line 74
    .line 75
    move-result v2

    .line 76
    invoke-direct {v0, v1, p0, v2}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$b;-><init>(ZZZ)V

    .line 77
    .line 78
    .line 79
    return-object v0
.end method

.method private final refreshDeviceNotificationsState()V
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->_state:LQj/j0;

    .line 2
    .line 3
    :cond_0
    invoke-interface {v0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    move-object v2, v1

    .line 8
    check-cast v2, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;

    .line 9
    .line 10
    invoke-direct {p0}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->areDeviceNotificationsEnabled()Z

    .line 11
    .line 12
    .line 13
    move-result v3

    .line 14
    const/4 v6, 0x0

    .line 15
    const/4 v7, 0x0

    .line 16
    const/4 v4, 0x0

    .line 17
    const/4 v5, 0x0

    .line 18
    const/16 v8, 0x7d

    .line 19
    .line 20
    invoke-static/range {v2 .. v8}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;->a(Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;ZZZZZI)Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-interface {v0, v1, v2}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_0

    .line 29
    .line 30
    return-void
.end method

.method private final setPushSetting(Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;ZLoi/l;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;",
            "Z",
            "Loi/l<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {p3, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->pushSettingJobs:Ljava/util/Map;

    .line 9
    .line 10
    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, LNj/r0;

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    invoke-interface {v0, v1}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->pushSettingJobs:Ljava/util/Map;

    .line 23
    .line 24
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    new-instance v2, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$h;

    .line 29
    .line 30
    invoke-direct {v2, p1, p2, p3, v1}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$h;-><init>(Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;ZLoi/l;Lkotlin/coroutines/Continuation;)V

    .line 31
    .line 32
    .line 33
    const/4 p2, 0x3

    .line 34
    invoke-static {p0, v1, v1, v2, p2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-interface {v0, p1, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method private final setRenewalReceiptsEnabled(Z)V
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->_state:LQj/j0;

    .line 2
    .line 3
    :goto_0
    invoke-interface {v0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    move-object v2, v1

    .line 8
    check-cast v2, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;

    .line 9
    .line 10
    const/4 v5, 0x0

    .line 11
    const/4 v6, 0x0

    .line 12
    const/4 v3, 0x0

    .line 13
    const/4 v4, 0x0

    .line 14
    const/16 v8, 0x5f

    .line 15
    .line 16
    move v7, p1

    .line 17
    invoke-static/range {v2 .. v8}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;->a(Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;ZZZZZI)Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-interface {v0, v1, p1}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_1

    .line 26
    .line 27
    iget-object p1, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->renewalReceiptsJob:LNj/r0;

    .line 28
    .line 29
    const/4 v0, 0x0

    .line 30
    if-eqz p1, :cond_0

    .line 31
    .line 32
    invoke-interface {p1, v0}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 33
    .line 34
    .line 35
    :cond_0
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    new-instance v1, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$i;

    .line 40
    .line 41
    invoke-direct {v1, v7, p0, v0}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$i;-><init>(ZLcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 42
    .line 43
    .line 44
    const/4 v2, 0x3

    .line 45
    invoke-static {p1, v0, v0, v1, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    iput-object p1, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->renewalReceiptsJob:LNj/r0;

    .line 50
    .line 51
    return-void

    .line 52
    :cond_1
    move p1, v7

    .line 53
    goto :goto_0
.end method


# virtual methods
.method public final getPreferenceItems(Loi/a;)Ljava/util/List;
    .locals 19
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/util/List<",
            "Lcom/apple/android/music/settings2/model/b;",
            ">;"
        }
    .end annotation

    .line 1
    move-object/from16 v2, p0

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const/4 v1, 0x1

    .line 5
    const-string v3, "onOpenDeviceNotificationSettings"

    .line 6
    .line 7
    move-object/from16 v10, p1

    .line 8
    .line 9
    invoke-static {v10, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v2}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    invoke-virtual {v3}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    iget-object v4, v2, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->_state:LQj/j0;

    .line 21
    .line 22
    invoke-interface {v4}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    move-object v7, v4

    .line 27
    check-cast v7, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;

    .line 28
    .line 29
    iget-boolean v4, v7, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;->b:Z

    .line 30
    .line 31
    const/4 v12, 0x0

    .line 32
    const-string v5, "getString(...)"

    .line 33
    .line 34
    if-nez v4, :cond_0

    .line 35
    .line 36
    const v0, 0x7f140192

    .line 37
    .line 38
    .line 39
    invoke-virtual {v3, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    const v1, 0x7f140191

    .line 44
    .line 45
    .line 46
    invoke-virtual {v3, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-static {v1, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    new-instance v4, Lcom/apple/android/music/settings2/model/b$b$b;

    .line 54
    .line 55
    const/4 v8, 0x0

    .line 56
    const/4 v9, 0x0

    .line 57
    const/4 v6, 0x0

    .line 58
    const/4 v7, 0x0

    .line 59
    const/16 v11, 0xfe

    .line 60
    .line 61
    move-object v5, v1

    .line 62
    invoke-direct/range {v4 .. v11}, Lcom/apple/android/music/settings2/model/b$b$b;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LSa/M;Loi/a;I)V

    .line 63
    .line 64
    .line 65
    invoke-static {v4}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    new-instance v2, Lcom/apple/android/music/settings2/model/b$a;

    .line 70
    .line 71
    const/16 v3, 0x33

    .line 72
    .line 73
    invoke-direct {v2, v12, v1, v0, v3}, Lcom/apple/android/music/settings2/model/b$a;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/CharSequence;I)V

    .line 74
    .line 75
    .line 76
    invoke-static {v2}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    return-object v0

    .line 81
    :cond_0
    const v4, 0x7f14012e

    .line 82
    .line 83
    .line 84
    invoke-virtual {v3, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v15

    .line 88
    invoke-static {v15, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    const v4, 0x7f14012f

    .line 92
    .line 93
    .line 94
    invoke-virtual {v3, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v16

    .line 98
    new-instance v13, Lcom/apple/android/music/settings2/model/b$b$e;

    .line 99
    .line 100
    new-instance v4, LSa/L;

    .line 101
    .line 102
    invoke-direct {v4, v2, v0}, LSa/L;-><init>(Ljava/lang/Object;I)V

    .line 103
    .line 104
    .line 105
    iget-boolean v14, v7, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;->c:Z

    .line 106
    .line 107
    iget-boolean v6, v7, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;->a:Z

    .line 108
    .line 109
    move-object/from16 v18, v4

    .line 110
    .line 111
    move/from16 v17, v6

    .line 112
    .line 113
    invoke-direct/range {v13 .. v18}, Lcom/apple/android/music/settings2/model/b$b$e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLoi/l;)V

    .line 114
    .line 115
    .line 116
    new-array v4, v1, [Lcom/apple/android/music/settings2/model/b$b;

    .line 117
    .line 118
    aput-object v13, v4, v0

    .line 119
    .line 120
    invoke-static {v4}, Lbi/o;->v([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 121
    .line 122
    .line 123
    move-result-object v8

    .line 124
    invoke-static {}, Lj8/w;->c()Z

    .line 125
    .line 126
    .line 127
    move-result v4

    .line 128
    if-eqz v4, :cond_1

    .line 129
    .line 130
    const v4, 0x7f140370

    .line 131
    .line 132
    .line 133
    invoke-virtual {v3, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v15

    .line 137
    invoke-static {v15, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    const v4, 0x7f14036f

    .line 141
    .line 142
    .line 143
    invoke-virtual {v3, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v16

    .line 147
    new-instance v13, Lcom/apple/android/music/settings2/model/b$b$e;

    .line 148
    .line 149
    new-instance v4, LAa/a;

    .line 150
    .line 151
    invoke-direct {v4, v2, v1}, LAa/a;-><init>(Ljava/lang/Object;I)V

    .line 152
    .line 153
    .line 154
    iget-boolean v14, v7, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;->d:Z

    .line 155
    .line 156
    iget-boolean v6, v7, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;->a:Z

    .line 157
    .line 158
    move-object/from16 v18, v4

    .line 159
    .line 160
    move/from16 v17, v6

    .line 161
    .line 162
    invoke-direct/range {v13 .. v18}, Lcom/apple/android/music/settings2/model/b$b$e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLoi/l;)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {v8, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    :cond_1
    const v4, 0x7f14012b

    .line 169
    .line 170
    .line 171
    invoke-virtual {v3, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v15

    .line 175
    invoke-static {v15, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    const v4, 0x7f14012c

    .line 179
    .line 180
    .line 181
    invoke-virtual {v3, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v16

    .line 185
    iget-boolean v4, v7, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;->a:Z

    .line 186
    .line 187
    if-eqz v4, :cond_2

    .line 188
    .line 189
    invoke-direct {v2}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->isSocialAvailable()Z

    .line 190
    .line 191
    .line 192
    move-result v4

    .line 193
    if-eqz v4, :cond_2

    .line 194
    .line 195
    move/from16 v17, v1

    .line 196
    .line 197
    goto :goto_0

    .line 198
    :cond_2
    move/from16 v17, v0

    .line 199
    .line 200
    :goto_0
    new-instance v13, Lcom/apple/android/music/settings2/model/b$b$e;

    .line 201
    .line 202
    new-instance v0, LS/M0;

    .line 203
    .line 204
    invoke-direct {v0, v2, v1}, LS/M0;-><init>(Ljava/lang/Object;I)V

    .line 205
    .line 206
    .line 207
    iget-boolean v14, v7, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;->e:Z

    .line 208
    .line 209
    move-object/from16 v18, v0

    .line 210
    .line 211
    invoke-direct/range {v13 .. v18}, Lcom/apple/android/music/settings2/model/b$b$e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLoi/l;)V

    .line 212
    .line 213
    .line 214
    invoke-virtual {v8, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 215
    .line 216
    .line 217
    invoke-direct {v2}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->isInvoiceSettingsEnabled()Z

    .line 218
    .line 219
    .line 220
    move-result v0

    .line 221
    if-eqz v0, :cond_3

    .line 222
    .line 223
    const v0, 0x7f1405bf

    .line 224
    .line 225
    .line 226
    invoke-virtual {v3, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object v15

    .line 230
    invoke-static {v15, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 231
    .line 232
    .line 233
    const v0, 0x7f1405be

    .line 234
    .line 235
    .line 236
    invoke-virtual {v3, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    move-result-object v16

    .line 240
    new-instance v0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$e;

    .line 241
    .line 242
    const-string v5, "setRenewalReceiptsEnabled(Z)V"

    .line 243
    .line 244
    const/4 v6, 0x0

    .line 245
    const/4 v1, 0x1

    .line 246
    const-class v3, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;

    .line 247
    .line 248
    const-string v4, "setRenewalReceiptsEnabled"

    .line 249
    .line 250
    invoke-direct/range {v0 .. v6}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 251
    .line 252
    .line 253
    new-instance v13, Lcom/apple/android/music/settings2/model/b$b$e;

    .line 254
    .line 255
    iget-boolean v14, v7, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;->f:Z

    .line 256
    .line 257
    iget-boolean v1, v7, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;->g:Z

    .line 258
    .line 259
    move-object/from16 v18, v0

    .line 260
    .line 261
    move/from16 v17, v1

    .line 262
    .line 263
    invoke-direct/range {v13 .. v18}, Lcom/apple/android/music/settings2/model/b$b$e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLoi/l;)V

    .line 264
    .line 265
    .line 266
    invoke-virtual {v8, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 267
    .line 268
    .line 269
    :cond_3
    new-instance v0, Lcom/apple/android/music/settings2/model/b$a;

    .line 270
    .line 271
    const/16 v1, 0x3b

    .line 272
    .line 273
    invoke-direct {v0, v12, v8, v12, v1}, Lcom/apple/android/music/settings2/model/b$a;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/CharSequence;I)V

    .line 274
    .line 275
    .line 276
    invoke-static {v0}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 277
    .line 278
    .line 279
    move-result-object v0

    .line 280
    return-object v0
.end method

.method public final getPreferencesStateFlow()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "LO2/e;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->preferencesStateFlow:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSettingsManager()Lja/E0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->settingsManager:Lja/E0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getState()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->state:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final loadOnStart()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->refreshDeviceNotificationsState()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->_state:LQj/j0;

    .line 5
    .line 6
    invoke-interface {v0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;

    .line 11
    .line 12
    iget-boolean v0, v0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;->b:Z

    .line 13
    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget-boolean v0, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->hasLoadedServerState:Z

    .line 18
    .line 19
    if-nez v0, :cond_2

    .line 20
    .line 21
    invoke-static {}, LA/b;->g()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    const/4 v0, 0x1

    .line 29
    iput-boolean v0, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->hasLoadedServerState:Z

    .line 30
    .line 31
    invoke-direct {p0}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->loadPushSettings()V

    .line 32
    .line 33
    .line 34
    invoke-direct {p0}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->loadRenewalReceiptsSetting()V

    .line 35
    .line 36
    .line 37
    :cond_2
    :goto_0
    return-void
.end method
