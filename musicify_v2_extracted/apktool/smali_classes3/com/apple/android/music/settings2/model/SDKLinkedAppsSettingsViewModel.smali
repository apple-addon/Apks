.class public final Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;
.super Landroidx/lifecycle/AndroidViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$a;,
        Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u0007\u0018\u0000 @2\u00020\u0001:\u0002ABB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u001a\u0010\u000c\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\tH\u0082@\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000e*\u0004\u0018\u00010\u000bH\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u000e\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u001d\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u000e\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J!\u0010\u001b\u001a\u00020\u00062\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00060\u0018\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJQ\u0010%\u001a\u0008\u0012\u0004\u0012\u00020$0\u001d2\u000c\u0010\u001f\u001a\u0008\u0012\u0004\u0012\u00020\u001e0\u001d2\u0006\u0010\u0011\u001a\u00020\u000e2\u000c\u0010!\u001a\u0008\u0012\u0004\u0012\u00020\t0 2\u0018\u0010#\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00060\"\u00a2\u0006\u0004\u0008%\u0010&R\u0017\u0010(\u001a\u00020\'8\u0006\u00a2\u0006\u000c\n\u0004\u0008(\u0010)\u001a\u0004\u0008*\u0010+R\u001a\u0010.\u001a\u0008\u0012\u0004\u0012\u00020-0,8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008.\u0010/R\u001d\u00101\u001a\u0008\u0012\u0004\u0012\u00020-008\u0006\u00a2\u0006\u000c\n\u0004\u00081\u00102\u001a\u0004\u00083\u00104R\u001b\u0010:\u001a\u0002058BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u00086\u00107\u001a\u0004\u00088\u00109R\u001b\u0010?\u001a\u00020;8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008<\u00107\u001a\u0004\u0008=\u0010>\u00a8\u0006C"
    }
    d2 = {
        "Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;",
        "Landroidx/lifecycle/AndroidViewModel;",
        "Landroid/app/Application;",
        "application",
        "<init>",
        "(Landroid/app/Application;)V",
        "",
        "loadLinkedApps",
        "()V",
        "",
        "musicId",
        "Lcom/apple/android/music/model/BaseResponse;",
        "revokeAppPermissions",
        "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "",
        "isSuccess",
        "(Lcom/apple/android/music/model/BaseResponse;)Z",
        "isEditMode",
        "setEditMode",
        "(Z)V",
        "appId",
        "isSelected",
        "setSelection",
        "(Ljava/lang/String;Z)V",
        "Lkotlin/Function1;",
        "",
        "onFinished",
        "revokeSelectedApps",
        "(Loi/l;)V",
        "",
        "LS9/e;",
        "apps",
        "",
        "selectedAppIds",
        "Lkotlin/Function2;",
        "onAppSelectionChanged",
        "Lcom/apple/android/music/settings2/model/b;",
        "getPreferenceItems",
        "(Ljava/util/List;ZLjava/util/Set;Loi/p;)Ljava/util/List;",
        "Lja/E0;",
        "settingsManager",
        "Lja/E0;",
        "getSettingsManager",
        "()Lja/E0;",
        "LQj/j0;",
        "Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$b;",
        "_state",
        "LQj/j0;",
        "LQj/x0;",
        "state",
        "LQj/x0;",
        "getState",
        "()LQj/x0;",
        "Lw9/a;",
        "mediaApi$delegate",
        "Lai/k;",
        "getMediaApi",
        "()Lw9/a;",
        "mediaApi",
        "Lcom/google/gson/Gson;",
        "gson$delegate",
        "getGson",
        "()Lcom/google/gson/Gson;",
        "gson",
        "Companion",
        "a",
        "b",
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

.field public static final Companion:Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$a;

.field private static final REVOKE_STATUS_SUCCESS:I = 0x0

.field private static final TAG:Ljava/lang/String; = "SDKLinkedAppsSettingsViewModel"


# instance fields
.field private final _state:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$b;",
            ">;"
        }
    .end annotation
.end field

.field private final gson$delegate:Lai/k;

.field private final mediaApi$delegate:Lai/k;

.field private final settingsManager:Lja/E0;

.field private final state:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$b;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;->Companion:Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/app/Application;)V
    .locals 1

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
    iput-object p1, p0, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;->settingsManager:Lja/E0;

    .line 16
    .line 17
    new-instance p1, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$b;

    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    invoke-direct {p1, v0}, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$b;-><init>(I)V

    .line 21
    .line 22
    .line 23
    invoke-static {p1}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    iput-object p1, p0, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;->_state:LQj/j0;

    .line 28
    .line 29
    invoke-static {p1}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    iput-object p1, p0, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;->state:LQj/x0;

    .line 34
    .line 35
    new-instance p1, LSa/j;

    .line 36
    .line 37
    const/4 v0, 0x1

    .line 38
    invoke-direct {p1, v0}, LSa/j;-><init>(I)V

    .line 39
    .line 40
    .line 41
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    iput-object p1, p0, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;->mediaApi$delegate:Lai/k;

    .line 46
    .line 47
    new-instance p1, LG5/h;

    .line 48
    .line 49
    const/4 v0, 0x2

    .line 50
    invoke-direct {p1, v0}, LG5/h;-><init>(I)V

    .line 51
    .line 52
    .line 53
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    iput-object p1, p0, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;->gson$delegate:Lai/k;

    .line 58
    .line 59
    invoke-direct {p0}, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;->loadLinkedApps()V

    .line 60
    .line 61
    .line 62
    return-void
.end method

.method public static synthetic a()Lw9/a;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;->mediaApi_delegate$lambda$0()Lw9/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static final synthetic access$getMediaApi(Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;)Lw9/a;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;->getMediaApi()Lw9/a;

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
    sget-object v0, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$get_state$p(Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;)LQj/j0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;->_state:LQj/j0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$isSuccess(Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;Lcom/apple/android/music/model/BaseResponse;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;->isSuccess(Lcom/apple/android/music/model/BaseResponse;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic access$revokeAppPermissions(Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;->revokeAppPermissions(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b()Lcom/google/gson/Gson;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;->gson_delegate$lambda$1()Lcom/google/gson/Gson;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic c(LS9/e;Loi/p;Z)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;->getPreferenceItems$lambda$9$lambda$8(LS9/e;Loi/p;Z)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final getGson()Lcom/google/gson/Gson;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;->gson$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/google/gson/Gson;

    .line 8
    .line 9
    return-object p0
.end method

.method private final getMediaApi()Lw9/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;->mediaApi$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lw9/a;

    .line 8
    .line 9
    return-object p0
.end method

.method private static final getPreferenceItems$lambda$9$lambda$8(LS9/e;Loi/p;Z)Lkotlin/Unit;
    .locals 0

    .line 1
    iget-object p0, p0, LS9/e;->a:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-interface {p1, p0, p2}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 13
    .line 14
    return-object p0
.end method

.method private static final gson_delegate$lambda$1()Lcom/google/gson/Gson;
    .locals 1

    .line 1
    new-instance v0, Lcom/google/gson/Gson;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/google/gson/Gson;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method private final isSuccess(Lcom/apple/android/music/model/BaseResponse;)Z
    .locals 1

    .line 1
    const/4 p0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseResponse;->getStatus()Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move-object p1, p0

    .line 10
    :goto_0
    instance-of v0, p1, Ljava/lang/Integer;

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    move-object p0, p1

    .line 15
    check-cast p0, Ljava/lang/Integer;

    .line 16
    .line 17
    :cond_1
    if-nez p0, :cond_2

    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_2
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    if-nez p0, :cond_3

    .line 25
    .line 26
    const/4 p0, 0x1

    .line 27
    return p0

    .line 28
    :cond_3
    :goto_1
    const/4 p0, 0x0

    .line 29
    return p0
.end method

.method private final loadLinkedApps()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$c;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$c;-><init>(Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 11
    .line 12
    sget-object v2, LXj/b;->b:LXj/b;

    .line 13
    .line 14
    invoke-virtual {v2, v0}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    new-instance v2, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$d;

    .line 19
    .line 20
    const/4 v3, 0x0

    .line 21
    invoke-direct {v2, p0, v3}, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$d;-><init>(Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 22
    .line 23
    .line 24
    const/4 p0, 0x2

    .line 25
    invoke-static {v1, v0, v3, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method private static final mediaApi_delegate$lambda$0()Lw9/a;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getMediaApiWithHTTPCache()Lw9/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method private final revokeAppPermissions(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/model/BaseResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$e;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$e;->d:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$e;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$e;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$e;-><init>(Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$e;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$e;->d:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p0, v0, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$e;->a:Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;

    .line 37
    .line 38
    :try_start_0
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    :try_start_1
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 54
    .line 55
    .line 56
    iput-object p0, v0, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$e;->a:Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;

    .line 57
    .line 58
    iput v3, v0, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$e;->d:I

    .line 59
    .line 60
    invoke-static {p1, v0}, LLb/b;->a(Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    if-ne p2, v1, :cond_3

    .line 65
    .line 66
    return-object v1

    .line 67
    :cond_3
    :goto_1
    check-cast p2, Ljava/lang/String;

    .line 68
    .line 69
    invoke-direct {p0}, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;->getGson()Lcom/google/gson/Gson;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    const-class p1, Lcom/apple/android/music/model/BaseResponse;

    .line 74
    .line 75
    invoke-virtual {p0, p2, p1}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    check-cast p0, Lcom/apple/android/music/model/BaseResponse;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 80
    .line 81
    return-object p0

    .line 82
    :catch_0
    const/4 p0, 0x0

    .line 83
    return-object p0
.end method


# virtual methods
.method public final getPreferenceItems(Ljava/util/List;ZLjava/util/Set;Loi/p;)Ljava/util/List;
    .locals 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LS9/e;",
            ">;Z",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;",
            "Loi/p<",
            "-",
            "Ljava/lang/String;",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/util/List<",
            "Lcom/apple/android/music/settings2/model/b;",
            ">;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p3

    .line 4
    .line 5
    move-object/from16 v2, p4

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    const/4 v4, 0x0

    .line 9
    const-string v5, "apps"

    .line 10
    .line 11
    invoke-static {v0, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v5, "selectedAppIds"

    .line 15
    .line 16
    invoke-static {v1, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const-string v5, "onAppSelectionChanged"

    .line 20
    .line 21
    invoke-static {v2, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual/range {p0 .. p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 25
    .line 26
    .line 27
    move-result-object v5

    .line 28
    invoke-virtual {v5}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 29
    .line 30
    .line 31
    move-result-object v5

    .line 32
    check-cast v0, Ljava/lang/Iterable;

    .line 33
    .line 34
    new-instance v6, Ljava/util/ArrayList;

    .line 35
    .line 36
    const/16 v7, 0xa

    .line 37
    .line 38
    invoke-static {v0, v7}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 39
    .line 40
    .line 41
    move-result v7

    .line 42
    invoke-direct {v6, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 43
    .line 44
    .line 45
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 50
    .line 51
    .line 52
    move-result v7

    .line 53
    if-eqz v7, :cond_2

    .line 54
    .line 55
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v7

    .line 59
    check-cast v7, LS9/e;

    .line 60
    .line 61
    iget-object v8, v7, LS9/e;->b:Ljava/lang/String;

    .line 62
    .line 63
    if-nez v8, :cond_0

    .line 64
    .line 65
    const-string v8, ""

    .line 66
    .line 67
    :cond_0
    move-object v10, v8

    .line 68
    iget-object v8, v7, LS9/e;->a:Ljava/lang/String;

    .line 69
    .line 70
    if-eqz v8, :cond_1

    .line 71
    .line 72
    move-object v9, v1

    .line 73
    check-cast v9, Ljava/lang/Iterable;

    .line 74
    .line 75
    invoke-static {v9, v8}, Lbi/v;->T(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v8

    .line 79
    if-eqz v8, :cond_1

    .line 80
    .line 81
    move v15, v3

    .line 82
    goto :goto_1

    .line 83
    :cond_1
    move v15, v4

    .line 84
    :goto_1
    new-instance v9, Lcom/apple/android/music/settings2/model/b$b$c;

    .line 85
    .line 86
    new-instance v8, LSa/P;

    .line 87
    .line 88
    invoke-direct {v8, v7, v4, v2}, LSa/P;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    const/4 v12, 0x0

    .line 92
    const/4 v13, 0x0

    .line 93
    const/4 v11, 0x0

    .line 94
    const/16 v17, 0x36

    .line 95
    .line 96
    move/from16 v14, p2

    .line 97
    .line 98
    move-object/from16 v16, v8

    .line 99
    .line 100
    invoke-direct/range {v9 .. v17}, Lcom/apple/android/music/settings2/model/b$b$c;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LSa/M;ZZLoi/l;I)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v6, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    goto :goto_0

    .line 107
    :cond_2
    new-instance v0, Lcom/apple/android/music/settings2/model/b$b$j;

    .line 108
    .line 109
    const v1, 0x7f1401d1

    .line 110
    .line 111
    .line 112
    invoke-virtual {v5, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    const-string v2, "getString(...)"

    .line 117
    .line 118
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    const/16 v2, 0xc

    .line 122
    .line 123
    const/4 v5, 0x0

    .line 124
    invoke-direct {v0, v1, v5, v2}, Lcom/apple/android/music/settings2/model/b$b$j;-><init>(Ljava/lang/String;Ljava/lang/String;I)V

    .line 125
    .line 126
    .line 127
    new-instance v1, Lcom/apple/android/music/settings2/model/b$a;

    .line 128
    .line 129
    const/16 v2, 0x3b

    .line 130
    .line 131
    invoke-direct {v1, v5, v6, v5, v2}, Lcom/apple/android/music/settings2/model/b$a;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/CharSequence;I)V

    .line 132
    .line 133
    .line 134
    const/4 v2, 0x2

    .line 135
    new-array v2, v2, [Lcom/apple/android/music/settings2/model/b;

    .line 136
    .line 137
    aput-object v0, v2, v4

    .line 138
    .line 139
    aput-object v1, v2, v3

    .line 140
    .line 141
    invoke-static {v2}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    return-object v0
.end method

.method public final getSettingsManager()Lja/E0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;->settingsManager:Lja/E0;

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
            "Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$b;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;->state:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final revokeSelectedApps(Loi/l;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "onFinished"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;->_state:LQj/j0;

    .line 7
    .line 8
    invoke-interface {v0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$b;

    .line 13
    .line 14
    iget-object v0, v0, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$b;->c:Ljava/util/Set;

    .line 15
    .line 16
    invoke-interface {v0}, Ljava/util/Set;->isEmpty()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-nez v1, :cond_2

    .line 21
    .line 22
    iget-object v1, p0, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;->_state:LQj/j0;

    .line 23
    .line 24
    invoke-interface {v1}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    check-cast v1, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$b;

    .line 29
    .line 30
    iget-boolean v1, v1, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$b;->d:Z

    .line 31
    .line 32
    if-eqz v1, :cond_0

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    iget-object v1, p0, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;->_state:LQj/j0;

    .line 36
    .line 37
    :cond_1
    invoke-interface {v1}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    move-object v3, v2

    .line 42
    check-cast v3, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$b;

    .line 43
    .line 44
    const/4 v4, 0x7

    .line 45
    const/4 v5, 0x0

    .line 46
    const/4 v6, 0x0

    .line 47
    invoke-static {v3, v6, v5, v6, v4}, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$b;->a(Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$b;Ljava/util/List;ZLjava/util/Set;I)Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$b;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    invoke-interface {v1, v2, v3}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    if-eqz v2, :cond_1

    .line 56
    .line 57
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    new-instance v2, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$f;

    .line 62
    .line 63
    invoke-direct {v2, p0, p1, v0, v6}, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$f;-><init>(Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;Loi/l;Ljava/util/Set;Lkotlin/coroutines/Continuation;)V

    .line 64
    .line 65
    .line 66
    const/4 p0, 0x3

    .line 67
    invoke-static {v1, v6, v6, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 68
    .line 69
    .line 70
    :cond_2
    :goto_0
    return-void
.end method

.method public final setEditMode(Z)V
    .locals 5

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;->_state:LQj/j0;

    .line 2
    .line 3
    :cond_0
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    move-object v1, v0

    .line 8
    check-cast v1, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$b;

    .line 9
    .line 10
    if-eqz p1, :cond_1

    .line 11
    .line 12
    iget-object v2, v1, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$b;->c:Ljava/util/Set;

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_1
    sget-object v2, Lbi/z;->a:Lbi/z;

    .line 16
    .line 17
    :goto_0
    const/16 v3, 0x9

    .line 18
    .line 19
    const/4 v4, 0x0

    .line 20
    invoke-static {v1, v4, p1, v2, v3}, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$b;->a(Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$b;Ljava/util/List;ZLjava/util/Set;I)Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$b;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-interface {p0, v0, v1}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    return-void
.end method

.method public final setSelection(Ljava/lang/String;Z)V
    .locals 6

    .line 1
    const-string v0, "appId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;->_state:LQj/j0;

    .line 7
    .line 8
    :cond_0
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    move-object v1, v0

    .line 13
    check-cast v1, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$b;

    .line 14
    .line 15
    if-eqz p2, :cond_1

    .line 16
    .line 17
    iget-object v2, v1, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$b;->c:Ljava/util/Set;

    .line 18
    .line 19
    invoke-static {v2, p1}, Lbi/L;->v(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/LinkedHashSet;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    iget-object v2, v1, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$b;->c:Ljava/util/Set;

    .line 25
    .line 26
    invoke-static {v2, p1}, Lbi/L;->r(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/LinkedHashSet;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    :goto_0
    const/4 v3, 0x0

    .line 31
    const/4 v4, 0x0

    .line 32
    const/16 v5, 0xb

    .line 33
    .line 34
    invoke-static {v1, v3, v4, v2, v5}, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$b;->a(Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$b;Ljava/util/List;ZLjava/util/Set;I)Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$b;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-interface {p0, v0, v1}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-eqz v0, :cond_0

    .line 43
    .line 44
    return-void
.end method
