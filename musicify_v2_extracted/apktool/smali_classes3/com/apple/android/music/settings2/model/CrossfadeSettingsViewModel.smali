.class public final Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel;
.super Landroidx/lifecycle/AndroidViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0007\u0018\u00002\u00020\u0001:\u0001&B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0017\u0010\u000c\u001a\u00020\u00082\u0006\u0010\u000b\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u000c\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0013\u0010\u0012\u001a\u0008\u0012\u0004\u0012\u00020\u00110\u0010\u00a2\u0006\u0004\u0008\u0012\u0010\u0013R\u0017\u0010\u0015\u001a\u00020\u00148\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0015\u0010\u0016\u001a\u0004\u0008\u0017\u0010\u0018R\u001a\u0010\u001b\u001a\u0008\u0012\u0004\u0012\u00020\u001a0\u00198\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001b\u0010\u001cR\u001d\u0010\u001e\u001a\u0008\u0012\u0004\u0012\u00020\u001a0\u001d8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001e\u0010\u001f\u001a\u0004\u0008 \u0010!R\u0014\u0010%\u001a\u00020\"8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008#\u0010$\u00a8\u0006\'"
    }
    d2 = {
        "Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel;",
        "Landroidx/lifecycle/AndroidViewModel;",
        "Landroid/app/Application;",
        "application",
        "<init>",
        "(Landroid/app/Application;)V",
        "",
        "newState",
        "",
        "setCrossFadeState",
        "(I)V",
        "seconds",
        "setCrossFadeDuration",
        "",
        "durationLabel",
        "(I)Ljava/lang/String;",
        "",
        "Lcom/apple/android/music/settings2/model/b;",
        "getPreferenceItems",
        "()Ljava/util/List;",
        "Lja/E0;",
        "settingsManager",
        "Lja/E0;",
        "getSettingsManager",
        "()Lja/E0;",
        "LQj/j0;",
        "Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel$a;",
        "_state",
        "LQj/j0;",
        "LQj/x0;",
        "state",
        "LQj/x0;",
        "getState",
        "()LQj/x0;",
        "Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;",
        "getMediaPlaybackPreferences",
        "()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;",
        "mediaPlaybackPreferences",
        "a",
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


# instance fields
.field private final _state:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel$a;",
            ">;"
        }
    .end annotation
.end field

.field private final settingsManager:Lja/E0;

.field private final state:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel$a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/app/Application;)V
    .locals 2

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
    iput-object p1, p0, Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel;->settingsManager:Lja/E0;

    .line 16
    .line 17
    new-instance p1, Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel$a;

    .line 18
    .line 19
    invoke-direct {p0}, Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel;->getMediaPlaybackPreferences()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getCrossFadeState()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    invoke-direct {p0}, Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel;->getMediaPlaybackPreferences()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v1}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getCrossFadeDuration()I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    invoke-direct {p1, v0, v1}, Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel$a;-><init>(II)V

    .line 36
    .line 37
    .line 38
    invoke-static {p1}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    iput-object p1, p0, Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel;->_state:LQj/j0;

    .line 43
    .line 44
    invoke-static {p1}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    iput-object v0, p0, Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel;->state:LQj/x0;

    .line 49
    .line 50
    invoke-virtual {p1}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    check-cast p0, Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel$a;

    .line 55
    .line 56
    iget p0, p0, Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel$a;->a:I

    .line 57
    .line 58
    const/4 v0, 0x1

    .line 59
    if-ne p0, v0, :cond_0

    .line 60
    .line 61
    invoke-virtual {p1}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    check-cast p0, Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel$a;

    .line 66
    .line 67
    iget p0, p0, Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel$a;->b:I

    .line 68
    .line 69
    invoke-static {p0}, Lcom/apple/android/music/player/L0;->Q(I)V

    .line 70
    .line 71
    .line 72
    :cond_0
    return-void
.end method

.method public static synthetic a(Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel;->getPreferenceItems$lambda$2(Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$setCrossFadeDuration(Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel;->setCrossFadeDuration(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel;->getPreferenceItems$lambda$1(Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel;->getPreferenceItems$lambda$0(Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final durationLabel(I)Ljava/lang/String;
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
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const v1, 0x7f120027

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0, v1, p1, v0}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    const-string p1, "getQuantityString(...)"

    .line 29
    .line 30
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    return-object p0
.end method

.method private final getMediaPlaybackPreferences()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string v0, "getInstance(...)"

    .line 6
    .line 7
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-object p0
.end method

.method private static final getPreferenceItems$lambda$0(Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel;)Lkotlin/Unit;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel;->setCrossFadeState(I)V

    .line 3
    .line 4
    .line 5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    .line 7
    return-object p0
.end method

.method private static final getPreferenceItems$lambda$1(Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel;)Lkotlin/Unit;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel;->setCrossFadeState(I)V

    .line 3
    .line 4
    .line 5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    .line 7
    return-object p0
.end method

.method private static final getPreferenceItems$lambda$2(Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel;)Lkotlin/Unit;
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-direct {p0, v0}, Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel;->setCrossFadeState(I)V

    .line 3
    .line 4
    .line 5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    .line 7
    return-object p0
.end method

.method private final setCrossFadeDuration(I)V
    .locals 3

    .line 1
    const/16 v0, 0xc

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {p1, v1, v0}, Lui/j;->h(III)I

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    iget-object v0, p0, Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel;->_state:LQj/j0;

    .line 9
    .line 10
    invoke-interface {v0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel$a;

    .line 15
    .line 16
    iget v0, v0, Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel$a;->b:I

    .line 17
    .line 18
    if-ne p1, v0, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-direct {p0}, Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel;->getMediaPlaybackPreferences()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0, p1}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->setCrossFadeDuration(I)V

    .line 26
    .line 27
    .line 28
    invoke-static {p1}, Lcom/apple/android/music/player/L0;->Q(I)V

    .line 29
    .line 30
    .line 31
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel;->_state:LQj/j0;

    .line 32
    .line 33
    :cond_1
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    move-object v1, v0

    .line 38
    check-cast v1, Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel$a;

    .line 39
    .line 40
    iget v2, v1, Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel$a;->a:I

    .line 41
    .line 42
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    .line 44
    .line 45
    new-instance v1, Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel$a;

    .line 46
    .line 47
    invoke-direct {v1, v2, p1}, Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel$a;-><init>(II)V

    .line 48
    .line 49
    .line 50
    invoke-interface {p0, v0, v1}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    if-eqz v0, :cond_1

    .line 55
    .line 56
    :goto_0
    return-void
.end method

.method private final setCrossFadeState(I)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel;->_state:LQj/j0;

    .line 2
    .line 3
    invoke-interface {v0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel$a;

    .line 8
    .line 9
    iget v0, v0, Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel$a;->a:I

    .line 10
    .line 11
    if-ne p1, v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-direct {p0}, Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel;->getMediaPlaybackPreferences()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0, p1}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->setCrossFadeState(I)V

    .line 19
    .line 20
    .line 21
    sget-object v0, Lcom/apple/android/music/player/L0;->a:Lcom/apple/android/music/player/L0;

    .line 22
    .line 23
    const-string v0, "com.apple.android.music.playback.action.ACTION_CROSSFADE_STATE_ARG"

    .line 24
    .line 25
    invoke-static {p1, v0}, LF9/f;->b(ILjava/lang/String;)Landroid/os/Bundle;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    new-instance v1, LJ4/r4;

    .line 30
    .line 31
    const-string v2, "com.apple.android.music.playback.action.ACTION_CROSSFADE_STATE"

    .line 32
    .line 33
    invoke-direct {v1, v2, v0}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 34
    .line 35
    .line 36
    sget-object v2, Lia/a;->f:LJ4/x;

    .line 37
    .line 38
    if-eqz v2, :cond_1

    .line 39
    .line 40
    invoke-virtual {v2, v1, v0}, LJ4/B;->q0(LJ4/r4;Landroid/os/Bundle;)LZf/q;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel;->_state:LQj/j0;

    .line 48
    .line 49
    :cond_2
    invoke-interface {v0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    move-object v2, v1

    .line 54
    check-cast v2, Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel$a;

    .line 55
    .line 56
    iget v3, v2, Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel$a;->b:I

    .line 57
    .line 58
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 59
    .line 60
    .line 61
    new-instance v2, Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel$a;

    .line 62
    .line 63
    invoke-direct {v2, p1, v3}, Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel$a;-><init>(II)V

    .line 64
    .line 65
    .line 66
    invoke-interface {v0, v1, v2}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    if-eqz v1, :cond_2

    .line 71
    .line 72
    const/4 v0, 0x1

    .line 73
    if-ne p1, v0, :cond_3

    .line 74
    .line 75
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel;->_state:LQj/j0;

    .line 76
    .line 77
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    check-cast p0, Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel$a;

    .line 82
    .line 83
    iget p0, p0, Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel$a;->b:I

    .line 84
    .line 85
    invoke-static {p0}, Lcom/apple/android/music/player/L0;->Q(I)V

    .line 86
    .line 87
    .line 88
    :cond_3
    :goto_0
    return-void
.end method


# virtual methods
.method public final getPreferenceItems()Ljava/util/List;
    .locals 31
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/settings2/model/b;",
            ">;"
        }
    .end annotation

    .line 1
    move-object/from16 v2, p0

    .line 2
    .line 3
    const/4 v7, 0x2

    .line 4
    const/4 v8, 0x0

    .line 5
    const/4 v9, 0x1

    .line 6
    iget-object v0, v2, Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel;->_state:LQj/j0;

    .line 7
    .line 8
    invoke-interface {v0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    move-object v10, v0

    .line 13
    check-cast v10, Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel$a;

    .line 14
    .line 15
    invoke-virtual {v2}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 20
    .line 21
    .line 22
    move-result-object v11

    .line 23
    iget v0, v10, Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel$a;->a:I

    .line 24
    .line 25
    if-ne v0, v9, :cond_0

    .line 26
    .line 27
    move v14, v9

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    move v14, v8

    .line 30
    :goto_0
    const v0, 0x7f140951

    .line 31
    .line 32
    .line 33
    invoke-virtual {v11, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    const-string v1, "getString(...)"

    .line 38
    .line 39
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    const v3, 0x7f140950

    .line 43
    .line 44
    .line 45
    invoke-virtual {v11, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v18

    .line 49
    iget v3, v10, Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel$a;->a:I

    .line 50
    .line 51
    if-nez v3, :cond_1

    .line 52
    .line 53
    move/from16 v17, v9

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_1
    move/from16 v17, v8

    .line 57
    .line 58
    :goto_1
    new-instance v15, Lcom/apple/android/music/settings2/model/b$b$g;

    .line 59
    .line 60
    new-instance v4, LE5/a;

    .line 61
    .line 62
    invoke-direct {v4, v2, v9}, LE5/a;-><init>(Ljava/lang/Object;I)V

    .line 63
    .line 64
    .line 65
    const/16 v19, 0x0

    .line 66
    .line 67
    const/16 v20, 0x0

    .line 68
    .line 69
    const/16 v22, 0x18

    .line 70
    .line 71
    move-object/from16 v16, v0

    .line 72
    .line 73
    move-object/from16 v21, v4

    .line 74
    .line 75
    invoke-direct/range {v15 .. v22}, Lcom/apple/android/music/settings2/model/b$b$g;-><init>(Ljava/lang/String;ZLjava/lang/String;ZZLoi/a;I)V

    .line 76
    .line 77
    .line 78
    move-object v0, v15

    .line 79
    const v4, 0x7f140953

    .line 80
    .line 81
    .line 82
    invoke-virtual {v11, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v13

    .line 86
    invoke-static {v13, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    iget v4, v10, Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel$a;->b:I

    .line 90
    .line 91
    if-eqz v14, :cond_2

    .line 92
    .line 93
    invoke-direct {v2, v4}, Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel;->durationLabel(I)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v5

    .line 97
    :goto_2
    move-object v15, v5

    .line 98
    goto :goto_3

    .line 99
    :cond_2
    const v5, 0x7f140952

    .line 100
    .line 101
    .line 102
    invoke-virtual {v11, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v5

    .line 106
    invoke-static {v5}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    goto :goto_2

    .line 110
    :goto_3
    xor-int/lit8 v17, v14, 0x1

    .line 111
    .line 112
    new-instance v12, Lcom/apple/android/music/settings2/model/b$b$g;

    .line 113
    .line 114
    new-instance v5, LSa/o;

    .line 115
    .line 116
    invoke-direct {v5, v2, v8}, LSa/o;-><init>(Ljava/lang/Object;I)V

    .line 117
    .line 118
    .line 119
    const/16 v19, 0x8

    .line 120
    .line 121
    const/16 v16, 0x0

    .line 122
    .line 123
    move-object/from16 v18, v5

    .line 124
    .line 125
    invoke-direct/range {v12 .. v19}, Lcom/apple/android/music/settings2/model/b$b$g;-><init>(Ljava/lang/String;ZLjava/lang/String;ZZLoi/a;I)V

    .line 126
    .line 127
    .line 128
    new-array v5, v7, [Lcom/apple/android/music/settings2/model/b$b;

    .line 129
    .line 130
    aput-object v0, v5, v8

    .line 131
    .line 132
    aput-object v12, v5, v9

    .line 133
    .line 134
    invoke-static {v5}, Lbi/o;->v([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 135
    .line 136
    .line 137
    move-result-object v12

    .line 138
    if-eqz v14, :cond_3

    .line 139
    .line 140
    new-instance v15, Lcom/apple/android/music/settings2/model/b$b$h;

    .line 141
    .line 142
    new-instance v13, Lui/f;

    .line 143
    .line 144
    const/16 v0, 0xc

    .line 145
    .line 146
    invoke-direct {v13, v9, v0, v9}, Lui/d;-><init>(III)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {v11}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 150
    .line 151
    .line 152
    move-result-object v5

    .line 153
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 154
    .line 155
    .line 156
    move-result-object v6

    .line 157
    filled-new-array {v6}, [Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v6

    .line 161
    const v14, 0x7f120010

    .line 162
    .line 163
    .line 164
    invoke-virtual {v5, v14, v9, v6}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v18

    .line 168
    invoke-virtual {v11}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 169
    .line 170
    .line 171
    move-result-object v5

    .line 172
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 173
    .line 174
    .line 175
    move-result-object v6

    .line 176
    filled-new-array {v6}, [Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move-result-object v6

    .line 180
    invoke-virtual {v5, v14, v0, v6}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object v19

    .line 184
    const v0, 0x7f140929

    .line 185
    .line 186
    .line 187
    invoke-virtual {v11, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v20

    .line 191
    invoke-direct {v2, v4}, Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel;->durationLabel(I)Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object v21

    .line 195
    new-instance v0, Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel$b;

    .line 196
    .line 197
    const-string v5, "setCrossFadeDuration(I)V"

    .line 198
    .line 199
    const/4 v6, 0x0

    .line 200
    move-object v4, v1

    .line 201
    const/4 v1, 0x1

    .line 202
    move v14, v3

    .line 203
    const-class v3, Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel;

    .line 204
    .line 205
    move-object/from16 v16, v4

    .line 206
    .line 207
    const-string v4, "setCrossFadeDuration"

    .line 208
    .line 209
    move v9, v14

    .line 210
    move-object/from16 v14, v16

    .line 211
    .line 212
    invoke-direct/range {v0 .. v6}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 213
    .line 214
    .line 215
    iget v1, v10, Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel$a;->b:I

    .line 216
    .line 217
    move-object/from16 v22, v0

    .line 218
    .line 219
    move/from16 v16, v1

    .line 220
    .line 221
    move-object/from16 v17, v13

    .line 222
    .line 223
    invoke-direct/range {v15 .. v22}, Lcom/apple/android/music/settings2/model/b$b$h;-><init>(ILui/f;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel$b;)V

    .line 224
    .line 225
    .line 226
    invoke-virtual {v12, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 227
    .line 228
    .line 229
    goto :goto_4

    .line 230
    :cond_3
    move-object v14, v1

    .line 231
    move v9, v3

    .line 232
    :goto_4
    new-instance v23, Lcom/apple/android/music/settings2/model/b$b$g;

    .line 233
    .line 234
    const v0, 0x7f140954

    .line 235
    .line 236
    .line 237
    invoke-virtual {v11, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    move-result-object v0

    .line 241
    invoke-static {v0, v14}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 242
    .line 243
    .line 244
    if-ne v9, v7, :cond_4

    .line 245
    .line 246
    const/16 v25, 0x1

    .line 247
    .line 248
    goto :goto_5

    .line 249
    :cond_4
    move/from16 v25, v8

    .line 250
    .line 251
    :goto_5
    new-instance v1, LSa/p;

    .line 252
    .line 253
    invoke-direct {v1, v2, v8}, LSa/p;-><init>(Ljava/lang/Object;I)V

    .line 254
    .line 255
    .line 256
    const/16 v27, 0x0

    .line 257
    .line 258
    const/16 v28, 0x0

    .line 259
    .line 260
    const/16 v26, 0x0

    .line 261
    .line 262
    const/16 v30, 0x1c

    .line 263
    .line 264
    move-object/from16 v24, v0

    .line 265
    .line 266
    move-object/from16 v29, v1

    .line 267
    .line 268
    invoke-direct/range {v23 .. v30}, Lcom/apple/android/music/settings2/model/b$b$g;-><init>(Ljava/lang/String;ZLjava/lang/String;ZZLoi/a;I)V

    .line 269
    .line 270
    .line 271
    move-object/from16 v0, v23

    .line 272
    .line 273
    invoke-virtual {v12, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 274
    .line 275
    .line 276
    new-instance v0, Lcom/apple/android/music/settings2/model/b$a;

    .line 277
    .line 278
    const/16 v1, 0x3b

    .line 279
    .line 280
    const/4 v2, 0x0

    .line 281
    invoke-direct {v0, v2, v12, v2, v1}, Lcom/apple/android/music/settings2/model/b$a;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/CharSequence;I)V

    .line 282
    .line 283
    .line 284
    invoke-static {v0}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 285
    .line 286
    .line 287
    move-result-object v0

    .line 288
    return-object v0
.end method

.method public final getSettingsManager()Lja/E0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel;->settingsManager:Lja/E0;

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
            "Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel$a;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel;->state:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method
