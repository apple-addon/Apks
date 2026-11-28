.class public final Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;
.super Landroidx/lifecycle/AndroidViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$c;,
        Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$d;,
        Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u0008\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\u0008\u0007\u0018\u0000 :2\u00020\u0001:\u0003;<=B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J/\u0010\r\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u000b2\u0018\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0008\u0012\u0004\u0012\u00020\t0\u00070\u0006H\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\'\u0010\u0011\u001a\u0004\u0018\u00010\t2\u000c\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u000b2\u0006\u0010\u0010\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J%\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00132\u000c\u0010\u0016\u001a\u0008\u0012\u0004\u0012\u00020\u00150\u0006H\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0013H\u0002\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u0013H\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u0013H\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008!\u0010 J\u0017\u0010\"\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u0013H\u0002\u00a2\u0006\u0004\u0008\"\u0010\u001dJ\u000f\u0010#\u001a\u00020\u0015H\u0002\u00a2\u0006\u0004\u0008#\u0010$J\u000f\u0010%\u001a\u00020\u0015H\u0002\u00a2\u0006\u0004\u0008%\u0010$J9\u0010)\u001a\u0008\u0012\u0004\u0012\u00020(0\u000b2\u000e\u0008\u0002\u0010\u0016\u001a\u0008\u0012\u0004\u0012\u00020\u00150\u00062\u0014\u0008\u0002\u0010\'\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00150&\u00a2\u0006\u0004\u0008)\u0010*J\u000f\u0010+\u001a\u00020\u0015H\u0014\u00a2\u0006\u0004\u0008+\u0010$R\u0017\u0010-\u001a\u00020,8\u0006\u00a2\u0006\u000c\n\u0004\u0008-\u0010.\u001a\u0004\u0008/\u00100R\u001a\u00103\u001a\u0008\u0012\u0004\u0012\u000202018\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00083\u00104R\u001d\u00106\u001a\u0008\u0012\u0004\u0012\u000202058\u0006\u00a2\u0006\u000c\n\u0004\u00086\u00107\u001a\u0004\u00088\u00109\u00a8\u0006>"
    }
    d2 = {
        "Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;",
        "Landroidx/lifecycle/AndroidViewModel;",
        "Landroid/app/Application;",
        "application",
        "<init>",
        "(Landroid/app/Application;)V",
        "Lkotlin/Function0;",
        "",
        "",
        "",
        "load",
        "",
        "LSa/Q;",
        "ratingOptions",
        "(Loi/a;)Ljava/util/List;",
        "options",
        "rating",
        "selectedRatingLabel",
        "(Ljava/util/List;I)Ljava/lang/String;",
        "",
        "enabled",
        "",
        "onAgeVerificationRequired",
        "setRestrictionsEnabled",
        "(ZLoi/a;)V",
        "isAgeVerificationRequired",
        "()Z",
        "allowed",
        "setExplicitContentAllowed",
        "(Z)V",
        "setMusicVideosAllowed",
        "setMoviesRating",
        "(I)V",
        "setShowsRating",
        "setProfilesAndPostsAllowed",
        "resetToDefaults",
        "()V",
        "updateVideoRestrictionCookie",
        "Lkotlin/Function1;",
        "onExplicitSettingUpdated",
        "Lcom/apple/android/music/settings2/model/b;",
        "getPreferenceItems",
        "(Loi/a;Loi/l;)Ljava/util/List;",
        "onCleared",
        "Lja/E0;",
        "settingsManager",
        "Lja/E0;",
        "getSettingsManager",
        "()Lja/E0;",
        "LQj/j0;",
        "Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;",
        "_state",
        "LQj/j0;",
        "LQj/x0;",
        "state",
        "LQj/x0;",
        "getState",
        "()LQj/x0;",
        "Companion",
        "e",
        "d",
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

.field public static final Companion:Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$c;

.field private static final TAG:Ljava/lang/String; = "RestrictionsSettingsViewModel"


# instance fields
.field private final _state:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;",
            ">;"
        }
    .end annotation
.end field

.field private final settingsManager:Lja/E0;

.field private final state:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$c;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;->Companion:Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$c;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/app/Application;)V
    .locals 11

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
    move-object v0, p1

    .line 10
    check-cast v0, Lcom/apple/android/music/AppleMusicApplication;

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/apple/android/music/AppleMusicApplication;->e()Lja/E0;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;->settingsManager:Lja/E0;

    .line 17
    .line 18
    new-instance v1, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;

    .line 19
    .line 20
    sget-object v0, Lja/L0;->r:Lai/t;

    .line 21
    .line 22
    invoke-virtual {v0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, LQj/x0;

    .line 27
    .line 28
    invoke-interface {v0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    check-cast v0, Ljava/lang/Boolean;

    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    invoke-static {}, Lja/U;->a()Z

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {v0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->areMusicVideosAllowed()Z

    .line 47
    .line 48
    .line 49
    move-result v4

    .line 50
    invoke-static {}, Lja/T0;->a()Z

    .line 51
    .line 52
    .line 53
    move-result v5

    .line 54
    invoke-static {}, Lja/a1;->f()Z

    .line 55
    .line 56
    .line 57
    move-result v6

    .line 58
    sget-object v9, Lbi/x;->a:Lbi/x;

    .line 59
    .line 60
    const/16 v7, 0x384

    .line 61
    .line 62
    const/16 v8, 0x384

    .line 63
    .line 64
    move-object v10, v9

    .line 65
    invoke-direct/range {v1 .. v10}, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;-><init>(ZZZZZIILjava/util/List;Ljava/util/List;)V

    .line 66
    .line 67
    .line 68
    invoke-static {v1}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    iput-object v0, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;->_state:LQj/j0;

    .line 73
    .line 74
    invoke-static {v0}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    iput-object v0, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;->state:LQj/x0;

    .line 79
    .line 80
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    new-instance v1, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$a;

    .line 85
    .line 86
    const/4 v2, 0x0

    .line 87
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$a;-><init>(Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 88
    .line 89
    .line 90
    const/4 v3, 0x3

    .line 91
    invoke-static {v0, v2, v2, v1, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 92
    .line 93
    .line 94
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    new-instance v1, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$b;

    .line 99
    .line 100
    invoke-direct {v1, p0, p1, v2}, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$b;-><init>(Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;Landroid/app/Application;Lkotlin/coroutines/Continuation;)V

    .line 101
    .line 102
    .line 103
    invoke-static {v0, v2, v2, v1, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 104
    .line 105
    .line 106
    invoke-direct {p0}, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;->updateVideoRestrictionCookie()V

    .line 107
    .line 108
    .line 109
    return-void
.end method

.method public static synthetic a(Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;Loi/a;Z)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;->getPreferenceItems$lambda$3(Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;Loi/a;Z)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$get_state$p(Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;)LQj/j0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;->_state:LQj/j0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$ratingOptions(Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;Loi/a;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;->ratingOptions(Loi/a;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$setMoviesRating(Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;->setMoviesRating(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$setMusicVideosAllowed(Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;->setMusicVideosAllowed(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$setProfilesAndPostsAllowed(Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;->setProfilesAndPostsAllowed(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$setShowsRating(Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;->setShowsRating(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Loi/l;Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;Z)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;->getPreferenceItems$lambda$4(Loi/l;Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;Z)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Z)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;->getPreferenceItems$lambda$2(Z)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d()Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;->getPreferenceItems$lambda$1()Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic getPreferenceItems$default(Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;Loi/a;Loi/l;ILjava/lang/Object;)Ljava/util/List;
    .locals 0

    .line 1
    and-int/lit8 p4, p3, 0x1

    .line 2
    .line 3
    if-eqz p4, :cond_0

    .line 4
    .line 5
    new-instance p1, LCk/p;

    .line 6
    .line 7
    const/4 p4, 0x2

    .line 8
    invoke-direct {p1, p4}, LCk/p;-><init>(I)V

    .line 9
    .line 10
    .line 11
    :cond_0
    and-int/lit8 p3, p3, 0x2

    .line 12
    .line 13
    if-eqz p3, :cond_1

    .line 14
    .line 15
    new-instance p2, LI/a1;

    .line 16
    .line 17
    const/4 p3, 0x3

    .line 18
    invoke-direct {p2, p3}, LI/a1;-><init>(I)V

    .line 19
    .line 20
    .line 21
    :cond_1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;->getPreferenceItems(Loi/a;Loi/l;)Ljava/util/List;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method

.method private static final getPreferenceItems$lambda$1()Lkotlin/Unit;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object v0
.end method

.method private static final getPreferenceItems$lambda$2(Z)Lkotlin/Unit;
    .locals 0

    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object p0
.end method

.method private static final getPreferenceItems$lambda$3(Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;Loi/a;Z)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-direct {p0, p2, p1}, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;->setRestrictionsEnabled(ZLoi/a;)V

    .line 2
    .line 3
    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 5
    .line 6
    return-object p0
.end method

.method private static final getPreferenceItems$lambda$4(Loi/l;Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;Z)Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {p0, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    invoke-direct {p1, p2}, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;->setExplicitContentAllowed(Z)V

    .line 9
    .line 10
    .line 11
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    return-object p0
.end method

.method private final isAgeVerificationRequired()Z
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/utils/i;->i()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x2

    .line 6
    if-ne v0, v1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    invoke-static {}, Lcom/apple/android/music/utils/i;->z()Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    if-nez p0, :cond_0

    .line 20
    .line 21
    const/4 p0, 0x1

    .line 22
    return p0

    .line 23
    :cond_0
    const/4 p0, 0x0

    .line 24
    return p0
.end method

.method private final ratingOptions(Loi/a;)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "+",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            ">;>;)",
            "Ljava/util/List<",
            "LSa/Q;",
            ">;"
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-interface {p1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/util/Map;

    .line 6
    .line 7
    new-instance p1, Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-interface {p0}, Ljava/util/Map;->size()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-direct {p1, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 14
    .line 15
    .line 16
    invoke-interface {p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    check-cast v0, Ljava/util/Map$Entry;

    .line 35
    .line 36
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    check-cast v1, Ljava/lang/Number;

    .line 41
    .line 42
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    check-cast v0, Ljava/lang/String;

    .line 51
    .line 52
    new-instance v2, LSa/Q;

    .line 53
    .line 54
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    const/4 v3, 0x0

    .line 59
    invoke-direct {v2, v1, v0, v3}, LSa/Q;-><init>(Ljava/io/Serializable;Ljava/lang/String;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_0
    return-object p1

    .line 67
    :catch_0
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 68
    .line 69
    return-object p0
.end method

.method private final resetToDefaults()V
    .locals 13

    .line 1
    invoke-static {}, Lja/U;->a()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    invoke-static {}, Lcom/apple/android/music/utils/i;->i()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v2, 0x2

    .line 13
    if-ne v0, v2, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 20
    .line 21
    .line 22
    invoke-static {}, Lcom/apple/android/music/utils/i;->z()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 v0, 0x0

    .line 30
    move v4, v0

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    :goto_0
    move v4, v1

    .line 33
    :goto_1
    invoke-static {}, Lja/L0;->a()Lja/E0;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 38
    .line 39
    sget-object v3, Lja/L0;->d:LO2/e$a;

    .line 40
    .line 41
    invoke-virtual {v0, v3, v2}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-static {v0, v4}, Lcom/apple/android/music/utils/i;->A(Landroid/content/Context;Z)V

    .line 53
    .line 54
    .line 55
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    const/16 v8, 0x384

    .line 60
    .line 61
    invoke-virtual {v0, v8}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->setMovieMaxRatingAllowed(I)V

    .line 62
    .line 63
    .line 64
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    const/16 v9, 0x384

    .line 69
    .line 70
    invoke-virtual {v0, v9}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->setTvShowMaxRatingAllowed(I)V

    .line 71
    .line 72
    .line 73
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    const/4 v5, 0x1

    .line 78
    invoke-virtual {v0, v5}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->setMusicVideosAllowed(Z)V

    .line 79
    .line 80
    .line 81
    invoke-static {}, Lja/L0;->a()Lja/E0;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    sget-object v3, Lja/L0;->f:LO2/e$a;

    .line 86
    .line 87
    invoke-static {v8}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v6

    .line 91
    invoke-virtual {v0, v3, v6}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    invoke-static {}, Lja/L0;->a()Lja/E0;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    sget-object v3, Lja/L0;->g:LO2/e$a;

    .line 99
    .line 100
    invoke-static {v9}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v6

    .line 104
    invoke-virtual {v0, v3, v6}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    invoke-static {}, Lja/L0;->a()Lja/E0;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    sget-object v3, Lja/L0;->k:LO2/e$a;

    .line 112
    .line 113
    invoke-virtual {v0, v3, v2}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    invoke-static {v1}, Lja/T0;->j(Z)V

    .line 117
    .line 118
    .line 119
    invoke-direct {p0}, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;->updateVideoRestrictionCookie()V

    .line 120
    .line 121
    .line 122
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;->_state:LQj/j0;

    .line 123
    .line 124
    :cond_2
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    move-object v2, v0

    .line 129
    check-cast v2, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;

    .line 130
    .line 131
    const/4 v10, 0x0

    .line 132
    const/4 v11, 0x0

    .line 133
    const/4 v3, 0x0

    .line 134
    const/4 v6, 0x1

    .line 135
    const/4 v7, 0x0

    .line 136
    const/16 v12, 0x191

    .line 137
    .line 138
    invoke-static/range {v2 .. v12}, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->a(Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;ZZZZZIILjava/util/List;Ljava/util/List;I)Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;

    .line 139
    .line 140
    .line 141
    move-result-object v1

    .line 142
    invoke-interface {p0, v0, v1}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 143
    .line 144
    .line 145
    move-result v0

    .line 146
    if-eqz v0, :cond_2

    .line 147
    .line 148
    return-void
.end method

.method private final selectedRatingLabel(Ljava/util/List;I)Ljava/lang/String;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LSa/Q;",
            ">;I)",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/lang/Iterable;

    .line 2
    .line 3
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    const/4 v0, 0x0

    .line 12
    if-eqz p1, :cond_1

    .line 13
    .line 14
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    move-object v1, p1

    .line 19
    check-cast v1, LSa/Q;

    .line 20
    .line 21
    iget-object v1, v1, LSa/Q;->a:Ljava/io/Serializable;

    .line 22
    .line 23
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_0

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    move-object p1, v0

    .line 35
    :goto_0
    check-cast p1, LSa/Q;

    .line 36
    .line 37
    if-eqz p1, :cond_2

    .line 38
    .line 39
    iget-object p0, p1, LSa/Q;->b:Ljava/lang/String;

    .line 40
    .line 41
    return-object p0

    .line 42
    :cond_2
    return-object v0
.end method

.method private final setExplicitContentAllowed(Z)V
    .locals 12

    .line 1
    invoke-static {}, Lja/L0;->a()Lja/E0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 6
    .line 7
    sget-object v2, Lja/L0;->d:LO2/e$a;

    .line 8
    .line 9
    invoke-virtual {v0, v2, v1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-static {v0, p1}, Lcom/apple/android/music/utils/i;->A(Landroid/content/Context;Z)V

    .line 21
    .line 22
    .line 23
    invoke-static {}, Lcom/apple/android/music/utils/i;->i()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    const/4 v1, 0x1

    .line 28
    if-ne v0, v1, :cond_0

    .line 29
    .line 30
    invoke-static {p1}, Lja/U;->d(Z)V

    .line 31
    .line 32
    .line 33
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;->_state:LQj/j0;

    .line 34
    .line 35
    :goto_0
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    move-object v1, v0

    .line 40
    check-cast v1, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;

    .line 41
    .line 42
    const/4 v9, 0x0

    .line 43
    const/4 v10, 0x0

    .line 44
    const/4 v2, 0x0

    .line 45
    const/4 v4, 0x0

    .line 46
    const/4 v5, 0x0

    .line 47
    const/4 v6, 0x0

    .line 48
    const/4 v7, 0x0

    .line 49
    const/4 v8, 0x0

    .line 50
    const/16 v11, 0x1fd

    .line 51
    .line 52
    move v3, p1

    .line 53
    invoke-static/range {v1 .. v11}, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->a(Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;ZZZZZIILjava/util/List;Ljava/util/List;I)Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-interface {p0, v0, p1}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    if-eqz p1, :cond_1

    .line 62
    .line 63
    return-void

    .line 64
    :cond_1
    move p1, v3

    .line 65
    goto :goto_0
.end method

.method private final setMoviesRating(I)V
    .locals 12

    .line 1
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->setMovieMaxRatingAllowed(I)V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lja/L0;->a()Lja/E0;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    sget-object v1, Lja/L0;->f:LO2/e$a;

    .line 13
    .line 14
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {v0, v1, v2}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;->_state:LQj/j0;

    .line 22
    .line 23
    :goto_0
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    move-object v1, v0

    .line 28
    check-cast v1, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;

    .line 29
    .line 30
    const/4 v9, 0x0

    .line 31
    const/4 v10, 0x0

    .line 32
    const/4 v2, 0x0

    .line 33
    const/4 v3, 0x0

    .line 34
    const/4 v4, 0x0

    .line 35
    const/4 v5, 0x0

    .line 36
    const/4 v6, 0x0

    .line 37
    const/4 v8, 0x0

    .line 38
    const/16 v11, 0x1df

    .line 39
    .line 40
    move v7, p1

    .line 41
    invoke-static/range {v1 .. v11}, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->a(Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;ZZZZZIILjava/util/List;Ljava/util/List;I)Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-interface {p0, v0, p1}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    if-eqz p1, :cond_0

    .line 50
    .line 51
    return-void

    .line 52
    :cond_0
    move p1, v7

    .line 53
    goto :goto_0
.end method

.method private final setMusicVideosAllowed(Z)V
    .locals 12

    .line 1
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->setMusicVideosAllowed(Z)V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lja/L0;->a()Lja/E0;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    sget-object v2, Lja/L0;->k:LO2/e$a;

    .line 17
    .line 18
    invoke-virtual {v0, v2, v1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    invoke-direct {p0}, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;->updateVideoRestrictionCookie()V

    .line 22
    .line 23
    .line 24
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;->_state:LQj/j0;

    .line 25
    .line 26
    :goto_0
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    move-object v1, v0

    .line 31
    check-cast v1, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;

    .line 32
    .line 33
    const/4 v9, 0x0

    .line 34
    const/4 v10, 0x0

    .line 35
    const/4 v2, 0x0

    .line 36
    const/4 v3, 0x0

    .line 37
    const/4 v5, 0x0

    .line 38
    const/4 v6, 0x0

    .line 39
    const/4 v7, 0x0

    .line 40
    const/4 v8, 0x0

    .line 41
    const/16 v11, 0x1fb

    .line 42
    .line 43
    move v4, p1

    .line 44
    invoke-static/range {v1 .. v11}, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->a(Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;ZZZZZIILjava/util/List;Ljava/util/List;I)Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-interface {p0, v0, p1}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    if-eqz p1, :cond_0

    .line 53
    .line 54
    return-void

    .line 55
    :cond_0
    move p1, v4

    .line 56
    goto :goto_0
.end method

.method private final setProfilesAndPostsAllowed(Z)V
    .locals 12

    .line 1
    invoke-static {p1}, Lja/T0;->j(Z)V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;->_state:LQj/j0;

    .line 5
    .line 6
    :goto_0
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    move-object v1, v0

    .line 11
    check-cast v1, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;

    .line 12
    .line 13
    const/4 v9, 0x0

    .line 14
    const/4 v10, 0x0

    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x0

    .line 17
    const/4 v4, 0x0

    .line 18
    const/4 v6, 0x0

    .line 19
    const/4 v7, 0x0

    .line 20
    const/4 v8, 0x0

    .line 21
    const/16 v11, 0x1f7

    .line 22
    .line 23
    move v5, p1

    .line 24
    invoke-static/range {v1 .. v11}, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->a(Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;ZZZZZIILjava/util/List;Ljava/util/List;I)Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-interface {p0, v0, p1}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    if-eqz p1, :cond_0

    .line 33
    .line 34
    return-void

    .line 35
    :cond_0
    move p1, v5

    .line 36
    goto :goto_0
.end method

.method private final setRestrictionsEnabled(ZLoi/a;)V
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;->isAgeVerificationRequired()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-interface {p2}, Loi/a;->invoke()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    sget-object p2, Lja/L0;->a:Lja/L0;

    .line 14
    .line 15
    invoke-static {}, Lja/L0;->a()Lja/E0;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    sget-object v1, Lja/L0;->i:LO2/e$a;

    .line 24
    .line 25
    invoke-virtual {p2, v1, v0}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    iget-object p2, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;->_state:LQj/j0;

    .line 29
    .line 30
    :goto_0
    invoke-interface {p2}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    move-object v1, v0

    .line 35
    check-cast v1, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;

    .line 36
    .line 37
    const/4 v9, 0x0

    .line 38
    const/4 v10, 0x0

    .line 39
    const/4 v3, 0x0

    .line 40
    const/4 v4, 0x0

    .line 41
    const/4 v5, 0x0

    .line 42
    const/4 v6, 0x0

    .line 43
    const/4 v7, 0x0

    .line 44
    const/4 v8, 0x0

    .line 45
    const/16 v11, 0x1fe

    .line 46
    .line 47
    move v2, p1

    .line 48
    invoke-static/range {v1 .. v11}, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->a(Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;ZZZZZIILjava/util/List;Ljava/util/List;I)Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-interface {p2, v0, p1}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    if-eqz p1, :cond_2

    .line 57
    .line 58
    if-nez v2, :cond_1

    .line 59
    .line 60
    invoke-direct {p0}, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;->resetToDefaults()V

    .line 61
    .line 62
    .line 63
    :cond_1
    return-void

    .line 64
    :cond_2
    move p1, v2

    .line 65
    goto :goto_0
.end method

.method private final setShowsRating(I)V
    .locals 12

    .line 1
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->setTvShowMaxRatingAllowed(I)V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lja/L0;->a()Lja/E0;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    sget-object v1, Lja/L0;->g:LO2/e$a;

    .line 13
    .line 14
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {v0, v1, v2}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;->_state:LQj/j0;

    .line 22
    .line 23
    :goto_0
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    move-object v1, v0

    .line 28
    check-cast v1, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;

    .line 29
    .line 30
    const/4 v9, 0x0

    .line 31
    const/4 v10, 0x0

    .line 32
    const/4 v2, 0x0

    .line 33
    const/4 v3, 0x0

    .line 34
    const/4 v4, 0x0

    .line 35
    const/4 v5, 0x0

    .line 36
    const/4 v6, 0x0

    .line 37
    const/4 v7, 0x0

    .line 38
    const/16 v11, 0x1bf

    .line 39
    .line 40
    move v8, p1

    .line 41
    invoke-static/range {v1 .. v11}, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->a(Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;ZZZZZIILjava/util/List;Ljava/util/List;I)Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-interface {p0, v0, p1}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    if-eqz p1, :cond_0

    .line 50
    .line 51
    return-void

    .line 52
    :cond_0
    move p1, v8

    .line 53
    goto :goto_0
.end method

.method private final updateVideoRestrictionCookie()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->areMusicVideosAllowed()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    xor-int/lit8 p0, p0, 0x1

    .line 10
    .line 11
    const-string v0, "itrv="

    .line 12
    .line 13
    const-string v1, ";path=/;domain=.apple.com"

    .line 14
    .line 15
    invoke-static {p0, v0, v1}, LJ3/q;->d(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Llb/b;->e()Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v1}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-interface {v1}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->dsid()J

    .line 36
    .line 37
    .line 38
    move-result-wide v1

    .line 39
    invoke-interface {v0, p0, v1, v2}, Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;->setCookieFromHeaderValue(Ljava/lang/String;J)V

    .line 40
    .line 41
    .line 42
    return-void
.end method


# virtual methods
.method public final getPreferenceItems(Loi/a;Loi/l;)Ljava/util/List;
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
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
    move-object/from16 v2, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    move-object/from16 v1, p2

    .line 6
    .line 7
    const/4 v7, 0x1

    .line 8
    const-string v3, "onAgeVerificationRequired"

    .line 9
    .line 10
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const-string v3, "onExplicitSettingUpdated"

    .line 14
    .line 15
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iget-object v3, v2, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;->_state:LQj/j0;

    .line 19
    .line 20
    invoke-interface {v3}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    move-object v8, v3

    .line 25
    check-cast v8, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;

    .line 26
    .line 27
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 28
    .line 29
    .line 30
    move-result-object v9

    .line 31
    iget-boolean v4, v8, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->a:Z

    .line 32
    .line 33
    invoke-virtual {v2}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    invoke-virtual {v3}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    const v5, 0x7f14094d

    .line 42
    .line 43
    .line 44
    invoke-virtual {v3, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v12

    .line 48
    const-string v3, "getString(...)"

    .line 49
    .line 50
    invoke-static {v12, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    new-instance v10, Lcom/apple/android/music/settings2/model/b$b$e;

    .line 54
    .line 55
    new-instance v15, LO/z1;

    .line 56
    .line 57
    invoke-direct {v15, v2, v7, v0}, LO/z1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    const/4 v13, 0x0

    .line 61
    const/4 v14, 0x0

    .line 62
    const/16 v16, 0xc

    .line 63
    .line 64
    move v11, v4

    .line 65
    invoke-direct/range {v10 .. v16}, Lcom/apple/android/music/settings2/model/b$b$e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLoi/l;I)V

    .line 66
    .line 67
    .line 68
    move-object/from16 v16, v10

    .line 69
    .line 70
    invoke-virtual {v2}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    const v5, 0x7f14038f

    .line 79
    .line 80
    .line 81
    invoke-virtual {v0, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v12

    .line 85
    invoke-static {v12, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v2}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    const v5, 0x7f140190

    .line 97
    .line 98
    .line 99
    invoke-virtual {v0, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v13

    .line 103
    new-instance v10, Lcom/apple/android/music/settings2/model/b$b$e;

    .line 104
    .line 105
    new-instance v15, LS/P0;

    .line 106
    .line 107
    invoke-direct {v15, v1, v7, v2}, LS/P0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    iget-boolean v11, v8, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->b:Z

    .line 111
    .line 112
    move v14, v4

    .line 113
    invoke-direct/range {v10 .. v15}, Lcom/apple/android/music/settings2/model/b$b$e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLoi/l;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v2}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    const v1, 0x7f140390

    .line 125
    .line 126
    .line 127
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v11

    .line 131
    invoke-static {v11, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {v2}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    iget-boolean v1, v8, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->c:Z

    .line 143
    .line 144
    if-eqz v1, :cond_0

    .line 145
    .line 146
    const v1, 0x7f140391

    .line 147
    .line 148
    .line 149
    goto :goto_0

    .line 150
    :cond_0
    const v1, 0x7f140392

    .line 151
    .line 152
    .line 153
    :goto_0
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v12

    .line 157
    new-instance v0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$i;

    .line 158
    .line 159
    const-string v5, "setMusicVideosAllowed(Z)V"

    .line 160
    .line 161
    const/4 v6, 0x0

    .line 162
    const/4 v1, 0x1

    .line 163
    move-object v4, v3

    .line 164
    const-class v3, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;

    .line 165
    .line 166
    move-object v13, v4

    .line 167
    const-string v4, "setMusicVideosAllowed"

    .line 168
    .line 169
    invoke-direct/range {v0 .. v6}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 170
    .line 171
    .line 172
    move-object v6, v2

    .line 173
    move-object v5, v0

    .line 174
    new-instance v0, Lcom/apple/android/music/settings2/model/b$b$e;

    .line 175
    .line 176
    iget-boolean v1, v8, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->c:Z

    .line 177
    .line 178
    move-object v2, v11

    .line 179
    move-object v3, v12

    .line 180
    move v4, v14

    .line 181
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/settings2/model/b$b$e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLoi/l;)V

    .line 182
    .line 183
    .line 184
    const/4 v1, 0x3

    .line 185
    new-array v1, v1, [Lcom/apple/android/music/settings2/model/b$b;

    .line 186
    .line 187
    const/4 v2, 0x0

    .line 188
    aput-object v16, v1, v2

    .line 189
    .line 190
    aput-object v10, v1, v7

    .line 191
    .line 192
    const/4 v2, 0x2

    .line 193
    aput-object v0, v1, v2

    .line 194
    .line 195
    invoke-static {v1}, Lbi/o;->v([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 196
    .line 197
    .line 198
    move-result-object v10

    .line 199
    if-eqz v9, :cond_2

    .line 200
    .line 201
    invoke-virtual {v9}, Lcom/apple/android/music/storeapi/model/BagConfig;->isVideoSupported()Z

    .line 202
    .line 203
    .line 204
    move-result v0

    .line 205
    if-ne v0, v7, :cond_2

    .line 206
    .line 207
    iget-object v0, v8, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->h:Ljava/util/List;

    .line 208
    .line 209
    move-object v1, v0

    .line 210
    check-cast v1, Ljava/util/Collection;

    .line 211
    .line 212
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 213
    .line 214
    .line 215
    move-result v1

    .line 216
    if-nez v1, :cond_1

    .line 217
    .line 218
    invoke-virtual {v6}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 219
    .line 220
    .line 221
    move-result-object v1

    .line 222
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 223
    .line 224
    .line 225
    move-result-object v1

    .line 226
    const v2, 0x7f140a02

    .line 227
    .line 228
    .line 229
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    move-result-object v7

    .line 233
    invoke-static {v7, v13}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 234
    .line 235
    .line 236
    iget v1, v8, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->f:I

    .line 237
    .line 238
    invoke-direct {v6, v0, v1}, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;->selectedRatingLabel(Ljava/util/List;I)Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object v11

    .line 242
    new-instance v0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$f;

    .line 243
    .line 244
    const-string v5, "setMoviesRating(I)V"

    .line 245
    .line 246
    const/4 v6, 0x0

    .line 247
    const/4 v1, 0x1

    .line 248
    const-class v3, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;

    .line 249
    .line 250
    const-string v4, "setMoviesRating"

    .line 251
    .line 252
    move-object/from16 v2, p0

    .line 253
    .line 254
    invoke-direct/range {v0 .. v6}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 255
    .line 256
    .line 257
    move-object v12, v2

    .line 258
    move-object v6, v0

    .line 259
    new-instance v0, Lcom/apple/android/music/settings2/model/b$b$d;

    .line 260
    .line 261
    iget v1, v8, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->f:I

    .line 262
    .line 263
    iget-object v5, v8, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->h:Ljava/util/List;

    .line 264
    .line 265
    move-object v2, v7

    .line 266
    move-object v3, v11

    .line 267
    move v4, v14

    .line 268
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/settings2/model/b$b$d;-><init>(ILjava/lang/String;Ljava/lang/String;ZLjava/util/List;Loi/l;)V

    .line 269
    .line 270
    .line 271
    invoke-virtual {v10, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 272
    .line 273
    .line 274
    goto :goto_1

    .line 275
    :cond_1
    move-object v12, v6

    .line 276
    :goto_1
    iget-object v0, v8, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->i:Ljava/util/List;

    .line 277
    .line 278
    move-object v1, v0

    .line 279
    check-cast v1, Ljava/util/Collection;

    .line 280
    .line 281
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 282
    .line 283
    .line 284
    move-result v1

    .line 285
    if-nez v1, :cond_2

    .line 286
    .line 287
    invoke-virtual {v12}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 288
    .line 289
    .line 290
    move-result-object v1

    .line 291
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 292
    .line 293
    .line 294
    move-result-object v1

    .line 295
    const v2, 0x7f140a0a

    .line 296
    .line 297
    .line 298
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 299
    .line 300
    .line 301
    move-result-object v7

    .line 302
    invoke-static {v7, v13}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 303
    .line 304
    .line 305
    iget v1, v8, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->g:I

    .line 306
    .line 307
    invoke-direct {v12, v0, v1}, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;->selectedRatingLabel(Ljava/util/List;I)Ljava/lang/String;

    .line 308
    .line 309
    .line 310
    move-result-object v11

    .line 311
    new-instance v0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$g;

    .line 312
    .line 313
    const-string v5, "setShowsRating(I)V"

    .line 314
    .line 315
    const/4 v6, 0x0

    .line 316
    const/4 v1, 0x1

    .line 317
    const-class v3, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;

    .line 318
    .line 319
    const-string v4, "setShowsRating"

    .line 320
    .line 321
    move-object v2, v12

    .line 322
    invoke-direct/range {v0 .. v6}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 323
    .line 324
    .line 325
    move-object v6, v0

    .line 326
    new-instance v0, Lcom/apple/android/music/settings2/model/b$b$d;

    .line 327
    .line 328
    iget v1, v8, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->g:I

    .line 329
    .line 330
    iget-object v5, v8, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->i:Ljava/util/List;

    .line 331
    .line 332
    move-object v2, v7

    .line 333
    move-object v3, v11

    .line 334
    move v4, v14

    .line 335
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/settings2/model/b$b$d;-><init>(ILjava/lang/String;Ljava/lang/String;ZLjava/util/List;Loi/l;)V

    .line 336
    .line 337
    .line 338
    invoke-virtual {v10, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 339
    .line 340
    .line 341
    :cond_2
    if-eqz v9, :cond_3

    .line 342
    .line 343
    invoke-virtual {v9}, Lcom/apple/android/music/storeapi/model/BagConfig;->isConnectEnabled()Z

    .line 344
    .line 345
    .line 346
    move-result v0

    .line 347
    if-nez v0, :cond_3

    .line 348
    .line 349
    invoke-virtual {v9}, Lcom/apple/android/music/storeapi/model/BagConfig;->isAMFEnabled()Z

    .line 350
    .line 351
    .line 352
    move-result v0

    .line 353
    if-eqz v0, :cond_4

    .line 354
    .line 355
    :cond_3
    iget-boolean v0, v8, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->e:Z

    .line 356
    .line 357
    if-nez v0, :cond_4

    .line 358
    .line 359
    invoke-virtual/range {p0 .. p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 360
    .line 361
    .line 362
    move-result-object v0

    .line 363
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 364
    .line 365
    .line 366
    move-result-object v0

    .line 367
    const v1, 0x7f14097e

    .line 368
    .line 369
    .line 370
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 371
    .line 372
    .line 373
    move-result-object v7

    .line 374
    invoke-static {v7, v13}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 375
    .line 376
    .line 377
    new-instance v0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$h;

    .line 378
    .line 379
    const-string v5, "setProfilesAndPostsAllowed(Z)V"

    .line 380
    .line 381
    const/4 v6, 0x0

    .line 382
    const/4 v1, 0x1

    .line 383
    const-class v3, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;

    .line 384
    .line 385
    const-string v4, "setProfilesAndPostsAllowed"

    .line 386
    .line 387
    move-object/from16 v2, p0

    .line 388
    .line 389
    invoke-direct/range {v0 .. v6}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 390
    .line 391
    .line 392
    move-object v5, v0

    .line 393
    new-instance v0, Lcom/apple/android/music/settings2/model/b$b$e;

    .line 394
    .line 395
    iget-boolean v1, v8, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->d:Z

    .line 396
    .line 397
    const/4 v3, 0x0

    .line 398
    const/4 v6, 0x4

    .line 399
    move-object v2, v7

    .line 400
    move v4, v14

    .line 401
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/settings2/model/b$b$e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLoi/l;I)V

    .line 402
    .line 403
    .line 404
    invoke-virtual {v10, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 405
    .line 406
    .line 407
    :cond_4
    new-instance v0, Lcom/apple/android/music/settings2/model/b$a;

    .line 408
    .line 409
    const/16 v1, 0x3b

    .line 410
    .line 411
    const/4 v2, 0x0

    .line 412
    invoke-direct {v0, v2, v10, v2, v1}, Lcom/apple/android/music/settings2/model/b$a;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/CharSequence;I)V

    .line 413
    .line 414
    .line 415
    invoke-static {v0}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 416
    .line 417
    .line 418
    move-result-object v0

    .line 419
    return-object v0
.end method

.method public final getSettingsManager()Lja/E0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;->settingsManager:Lja/E0;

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
            "Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;->state:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public onCleared()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroidx/lifecycle/b0;->onCleared()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;->_state:LQj/j0;

    .line 5
    .line 6
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;

    .line 11
    .line 12
    iget-boolean p0, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->a:Z

    .line 13
    .line 14
    if-nez p0, :cond_0

    .line 15
    .line 16
    invoke-static {}, Lja/L0;->a()Lja/E0;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    sget-object v0, Lja/L0;->e:LO2/e$a;

    .line 21
    .line 22
    const-string v1, "-1"

    .line 23
    .line 24
    invoke-virtual {p0, v0, v1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
.end method
