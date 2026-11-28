.class public final Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel;
.super Landroidx/lifecycle/AndroidViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0007\u0018\u00002\u00020\u0001:\u0001!B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0017\u0010\u000c\u001a\u00020\u00082\u0006\u0010\u000b\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u000c\u0010\nJ\u0017\u0010\r\u001a\u00020\u00082\u0006\u0010\u000b\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\r\u0010\nJ\u001b\u0010\u0012\u001a\u0008\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u000f\u001a\u00020\u000e\u00a2\u0006\u0004\u0008\u0012\u0010\u0013R\u0017\u0010\u0015\u001a\u00020\u00148\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0015\u0010\u0016\u001a\u0004\u0008\u0017\u0010\u0018R\u001c\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00198\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001a\u0010\u001bR\u001f\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u001c8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001d\u0010\u001e\u001a\u0004\u0008\u001f\u0010 \u00a8\u0006\""
    }
    d2 = {
        "Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel;",
        "Landroidx/lifecycle/AndroidViewModel;",
        "Landroid/app/Application;",
        "application",
        "<init>",
        "(Landroid/app/Application;)V",
        "",
        "enabled",
        "",
        "setCellularDataEnabled",
        "(Z)V",
        "allowed",
        "setStreamingAllowed",
        "setDownloadAllowed",
        "Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel$b;",
        "currentState",
        "",
        "Lcom/apple/android/music/settings2/model/b;",
        "getPreferenceItems",
        "(Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel$b;)Ljava/util/List;",
        "Lja/E0;",
        "settingsManager",
        "Lja/E0;",
        "getSettingsManager",
        "()Lja/E0;",
        "LQj/j0;",
        "_state",
        "LQj/j0;",
        "LQj/x0;",
        "state",
        "LQj/x0;",
        "getState",
        "()LQj/x0;",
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


# instance fields
.field private final _state:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel$b;",
            ">;"
        }
    .end annotation
.end field

.field private final settingsManager:Lja/E0;

.field private final state:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel$b;",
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
    iput-object p1, p0, Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel;->settingsManager:Lja/E0;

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
    iput-object v0, p0, Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel;->_state:LQj/j0;

    .line 23
    .line 24
    invoke-static {v0}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iput-object v0, p0, Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel;->state:LQj/x0;

    .line 29
    .line 30
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    new-instance v1, Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel$a;

    .line 35
    .line 36
    invoke-direct {v1, p0, p1}, Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel$a;-><init>(Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 37
    .line 38
    .line 39
    const/4 p0, 0x3

    .line 40
    invoke-static {v0, p1, p1, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public static final synthetic access$get_state$p(Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel;)LQj/j0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel;->_state:LQj/j0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$setCellularDataEnabled(Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel;->setCellularDataEnabled(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$setDownloadAllowed(Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel;->setDownloadAllowed(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$setStreamingAllowed(Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel;->setStreamingAllowed(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final setCellularDataEnabled(Z)V
    .locals 4

    .line 1
    sget-object v0, Lja/u0;->a:Lja/u0;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lja/u0;->j()Lja/E0;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    sget-object v3, Lja/u0;->n:LO2/e$a;

    .line 15
    .line 16
    invoke-virtual {v1, v3, v2}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    sput-object v1, Lja/u0;->x:Ljava/lang/Boolean;

    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    invoke-static {}, Lja/u0;->j()Lja/E0;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    sget-object v1, Lja/u0;->l:LO2/e$a;

    .line 33
    .line 34
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-virtual {v0, v1, v2}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    sget-object v0, Lja/J;->a:Lja/J;

    .line 42
    .line 43
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    .line 45
    .line 46
    invoke-static {}, Lja/J;->g()Lja/E0;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    sget-object v2, Lja/J;->d:LO2/e$a;

    .line 55
    .line 56
    invoke-virtual {v0, v2, v1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {v0, p1}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->setCellularDataEnabled(Z)V

    .line 64
    .line 65
    .line 66
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel;->_state:LQj/j0;

    .line 67
    .line 68
    :cond_0
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    move-object v1, v0

    .line 73
    check-cast v1, Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel$b;

    .line 74
    .line 75
    if-eqz v1, :cond_1

    .line 76
    .line 77
    new-instance v1, Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel$b;

    .line 78
    .line 79
    invoke-direct {v1, p1, p1, p1}, Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel$b;-><init>(ZZZ)V

    .line 80
    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_1
    const/4 v1, 0x0

    .line 84
    :goto_0
    invoke-interface {p0, v0, v1}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    if-eqz v0, :cond_0

    .line 89
    .line 90
    return-void
.end method

.method private final setDownloadAllowed(Z)V
    .locals 4

    .line 1
    sget-object v0, Lja/J;->a:Lja/J;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lja/J;->g()Lja/E0;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    sget-object v2, Lja/J;->d:LO2/e$a;

    .line 15
    .line 16
    invoke-virtual {v0, v2, v1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel;->_state:LQj/j0;

    .line 20
    .line 21
    :cond_0
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    move-object v1, v0

    .line 26
    check-cast v1, Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel$b;

    .line 27
    .line 28
    if-eqz v1, :cond_1

    .line 29
    .line 30
    const/4 v2, 0x3

    .line 31
    const/4 v3, 0x0

    .line 32
    invoke-static {v1, v3, p1, v2}, Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel$b;->a(Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel$b;ZZI)Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel$b;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const/4 v1, 0x0

    .line 38
    :goto_0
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

.method private final setStreamingAllowed(Z)V
    .locals 4

    .line 1
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sput-object v0, Lja/u0;->x:Ljava/lang/Boolean;

    .line 6
    .line 7
    sget-object v0, Lja/u0;->a:Lja/u0;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    invoke-static {}, Lja/u0;->j()Lja/E0;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    sget-object v1, Lja/u0;->l:LO2/e$a;

    .line 17
    .line 18
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-virtual {v0, v1, v2}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0, p1}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->setCellularDataEnabled(Z)V

    .line 30
    .line 31
    .line 32
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel;->_state:LQj/j0;

    .line 33
    .line 34
    :cond_0
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    move-object v1, v0

    .line 39
    check-cast v1, Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel$b;

    .line 40
    .line 41
    if-eqz v1, :cond_1

    .line 42
    .line 43
    const/4 v2, 0x5

    .line 44
    const/4 v3, 0x0

    .line 45
    invoke-static {v1, p1, v3, v2}, Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel$b;->a(Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel$b;ZZI)Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel$b;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    goto :goto_0

    .line 50
    :cond_1
    const/4 v1, 0x0

    .line 51
    :goto_0
    invoke-interface {p0, v0, v1}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    if-eqz v0, :cond_0

    .line 56
    .line 57
    return-void
.end method


# virtual methods
.method public final getPreferenceItems(Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel$b;)Ljava/util/List;
    .locals 21
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel$b;",
            ")",
            "Ljava/util/List<",
            "Lcom/apple/android/music/settings2/model/b;",
            ">;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    const-string v1, "currentState"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual/range {p0 .. p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    new-instance v2, Lcom/apple/android/music/settings2/model/b$a;

    .line 17
    .line 18
    const v3, 0x7f1407e0

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v6

    .line 25
    const-string v3, "getString(...)"

    .line 26
    .line 27
    invoke-static {v6, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    new-instance v7, Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel$c;

    .line 31
    .line 32
    const-string v12, "setCellularDataEnabled(Z)V"

    .line 33
    .line 34
    const/4 v13, 0x0

    .line 35
    const/4 v8, 0x1

    .line 36
    const-class v10, Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel;

    .line 37
    .line 38
    const-string v11, "setCellularDataEnabled"

    .line 39
    .line 40
    move-object/from16 v9, p0

    .line 41
    .line 42
    invoke-direct/range {v7 .. v13}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 43
    .line 44
    .line 45
    new-instance v4, Lcom/apple/android/music/settings2/model/b$b$e;

    .line 46
    .line 47
    move-object v9, v7

    .line 48
    const/4 v7, 0x0

    .line 49
    const/4 v8, 0x0

    .line 50
    iget-boolean v14, v0, Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel$b;->a:Z

    .line 51
    .line 52
    const/16 v10, 0xc

    .line 53
    .line 54
    move v5, v14

    .line 55
    invoke-direct/range {v4 .. v10}, Lcom/apple/android/music/settings2/model/b$b$e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLoi/l;I)V

    .line 56
    .line 57
    .line 58
    const v6, 0x7f140920

    .line 59
    .line 60
    .line 61
    invoke-virtual {v1, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v12

    .line 65
    invoke-static {v12, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    new-instance v14, Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel$d;

    .line 69
    .line 70
    const-string v19, "setStreamingAllowed(Z)V"

    .line 71
    .line 72
    const/16 v20, 0x0

    .line 73
    .line 74
    const/4 v15, 0x1

    .line 75
    const-class v17, Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel;

    .line 76
    .line 77
    const-string v18, "setStreamingAllowed"

    .line 78
    .line 79
    move-object/from16 v16, p0

    .line 80
    .line 81
    invoke-direct/range {v14 .. v20}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 82
    .line 83
    .line 84
    new-instance v10, Lcom/apple/android/music/settings2/model/b$b$e;

    .line 85
    .line 86
    iget-boolean v11, v0, Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel$b;->b:Z

    .line 87
    .line 88
    const/4 v13, 0x0

    .line 89
    const/16 v16, 0x4

    .line 90
    .line 91
    move-object v15, v14

    .line 92
    move v14, v5

    .line 93
    invoke-direct/range {v10 .. v16}, Lcom/apple/android/music/settings2/model/b$b$e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLoi/l;I)V

    .line 94
    .line 95
    .line 96
    move-object v6, v10

    .line 97
    const v7, 0x7f14048a

    .line 98
    .line 99
    .line 100
    invoke-virtual {v1, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v12

    .line 104
    invoke-static {v12, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    new-instance v14, Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel$e;

    .line 108
    .line 109
    const-string v19, "setDownloadAllowed(Z)V"

    .line 110
    .line 111
    const/16 v20, 0x0

    .line 112
    .line 113
    const/4 v15, 0x1

    .line 114
    const-class v17, Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel;

    .line 115
    .line 116
    const-string v18, "setDownloadAllowed"

    .line 117
    .line 118
    move-object/from16 v16, p0

    .line 119
    .line 120
    invoke-direct/range {v14 .. v20}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 121
    .line 122
    .line 123
    new-instance v10, Lcom/apple/android/music/settings2/model/b$b$e;

    .line 124
    .line 125
    iget-boolean v11, v0, Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel$b;->c:Z

    .line 126
    .line 127
    const/4 v13, 0x0

    .line 128
    const/16 v16, 0x4

    .line 129
    .line 130
    move-object v15, v14

    .line 131
    move v14, v5

    .line 132
    invoke-direct/range {v10 .. v16}, Lcom/apple/android/music/settings2/model/b$b$e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLoi/l;I)V

    .line 133
    .line 134
    .line 135
    filled-new-array {v4, v6, v10}, [Lcom/apple/android/music/settings2/model/b$b$e;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    invoke-static {v0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    const/16 v1, 0x3b

    .line 144
    .line 145
    const/4 v3, 0x0

    .line 146
    invoke-direct {v2, v3, v0, v3, v1}, Lcom/apple/android/music/settings2/model/b$a;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/CharSequence;I)V

    .line 147
    .line 148
    .line 149
    invoke-static {v2}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    return-object v0
.end method

.method public final getSettingsManager()Lja/E0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel;->settingsManager:Lja/E0;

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
            "Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel$b;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel;->state:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method
