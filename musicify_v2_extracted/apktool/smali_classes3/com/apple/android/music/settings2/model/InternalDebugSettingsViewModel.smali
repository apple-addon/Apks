.class public final Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;
.super Landroidx/lifecycle/AndroidViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u001e\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0007\u0018\u0000 k2\u00020\u0001:\u0001lB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\r\u0010\r\u001a\u00020\n\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u001d\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\n\u00a2\u0006\u0004\u0008\u0014\u0010\u000eJ\u00a5\u0005\u0010C\u001a\u0008\u0012\u0004\u0012\u00020B0A2\u000e\u0008\u0002\u0010\u0016\u001a\u0008\u0012\u0004\u0012\u00020\n0\u00152\u0014\u0008\u0002\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u000e\u0008\u0002\u0010\u001a\u001a\u0008\u0012\u0004\u0012\u00020\n0\u00152\u0014\u0008\u0002\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u0014\u0008\u0002\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u0014\u0008\u0002\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u0014\u0008\u0002\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u0014\u0008\u0002\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u000e\u0008\u0002\u0010 \u001a\u0008\u0012\u0004\u0012\u00020\n0\u00152\u000e\u0008\u0002\u0010!\u001a\u0008\u0012\u0004\u0012\u00020\n0\u00152\u000e\u0008\u0002\u0010\"\u001a\u0008\u0012\u0004\u0012\u00020\n0\u00152\u0014\u0008\u0002\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u000e\u0008\u0002\u0010$\u001a\u0008\u0012\u0004\u0012\u00020\n0\u00152\u0014\u0008\u0002\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u000e\u0008\u0002\u0010&\u001a\u0008\u0012\u0004\u0012\u00020\n0\u00152\u0014\u0008\u0002\u0010\'\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u0014\u0008\u0002\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u000e\u0008\u0002\u0010)\u001a\u0008\u0012\u0004\u0012\u00020\n0\u00152\u000e\u0008\u0002\u0010*\u001a\u0008\u0012\u0004\u0012\u00020\n0\u00152\u000e\u0008\u0002\u0010+\u001a\u0008\u0012\u0004\u0012\u00020\n0\u00152\u000e\u0008\u0002\u0010,\u001a\u0008\u0012\u0004\u0012\u00020\n0\u00152\u0014\u0008\u0002\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u000e\u0008\u0002\u0010.\u001a\u0008\u0012\u0004\u0012\u00020\n0\u00152\u000e\u0008\u0002\u0010/\u001a\u0008\u0012\u0004\u0012\u00020\n0\u00152\u000e\u0008\u0002\u00100\u001a\u0008\u0012\u0004\u0012\u00020\n0\u00152\u000e\u0008\u0002\u00101\u001a\u0008\u0012\u0004\u0012\u00020\n0\u00152\u000e\u0008\u0002\u00102\u001a\u0008\u0012\u0004\u0012\u00020\n0\u00152\u000e\u0008\u0002\u00103\u001a\u0008\u0012\u0004\u0012\u00020\n0\u00152\u0014\u0008\u0002\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u000e\u0008\u0002\u00105\u001a\u0008\u0012\u0004\u0012\u00020\n0\u00152\u000e\u0008\u0002\u00106\u001a\u0008\u0012\u0004\u0012\u00020\n0\u00152\u0008\u0008\u0002\u00108\u001a\u0002072\u0008\u0008\u0002\u00109\u001a\u00020\u00182\u0008\u0008\u0002\u0010:\u001a\u00020\u00182\u0008\u0008\u0002\u0010;\u001a\u00020\u00182\u0008\u0008\u0002\u0010<\u001a\u00020\u00182\u0008\u0008\u0002\u0010=\u001a\u00020\u00182\u0008\u0008\u0002\u0010>\u001a\u00020\u00182\u0008\u0008\u0002\u0010?\u001a\u00020\u00082\u0008\u0008\u0002\u0010@\u001a\u00020\u0008\u00a2\u0006\u0004\u0008C\u0010DJ\u001d\u0010F\u001a\u00020E2\u000c\u00106\u001a\u0008\u0012\u0004\u0012\u00020\n0\u0015H\u0002\u00a2\u0006\u0004\u0008F\u0010GJ1\u0010H\u001a\u00020E2\u000c\u0010\u0016\u001a\u0008\u0012\u0004\u0012\u00020\n0\u00152\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u0017H\u0002\u00a2\u0006\u0004\u0008H\u0010IJ\u00b7\u0001\u0010J\u001a\u00020E2\u0006\u00108\u001a\u0002072\u0006\u0010:\u001a\u00020\u00182\u0006\u0010;\u001a\u00020\u00182\u0006\u0010<\u001a\u00020\u00182\u0006\u0010=\u001a\u00020\u00182\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u000c\u0010\u001a\u001a\u0008\u0012\u0004\u0012\u00020\n0\u00152\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u000c\u0010 \u001a\u0008\u0012\u0004\u0012\u00020\n0\u0015H\u0002\u00a2\u0006\u0004\u0008J\u0010KJ\u0081\u0002\u0010L\u001a\u00020E2\u0006\u0010>\u001a\u00020\u00182\u0006\u00109\u001a\u00020\u00182\u000c\u0010!\u001a\u0008\u0012\u0004\u0012\u00020\n0\u00152\u000c\u0010\"\u001a\u0008\u0012\u0004\u0012\u00020\n0\u00152\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u000c\u0010$\u001a\u0008\u0012\u0004\u0012\u00020\n0\u00152\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u000c\u0010&\u001a\u0008\u0012\u0004\u0012\u00020\n0\u00152\u0012\u0010\'\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u000c\u0010)\u001a\u0008\u0012\u0004\u0012\u00020\n0\u00152\u000c\u0010*\u001a\u0008\u0012\u0004\u0012\u00020\n0\u00152\u000c\u0010+\u001a\u0008\u0012\u0004\u0012\u00020\n0\u00152\u000c\u0010,\u001a\u0008\u0012\u0004\u0012\u00020\n0\u00152\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u000c\u0010.\u001a\u0008\u0012\u0004\u0012\u00020\n0\u0015H\u0002\u00a2\u0006\u0004\u0008L\u0010MJG\u0010N\u001a\u00020E2\u000c\u0010/\u001a\u0008\u0012\u0004\u0012\u00020\n0\u00152\u000c\u00100\u001a\u0008\u0012\u0004\u0012\u00020\n0\u00152\u000c\u00101\u001a\u0008\u0012\u0004\u0012\u00020\n0\u00152\u000c\u00102\u001a\u0008\u0012\u0004\u0012\u00020\n0\u0015H\u0002\u00a2\u0006\u0004\u0008N\u0010OJO\u0010P\u001a\u00020E2\u0006\u0010?\u001a\u00020\u00082\u0006\u0010@\u001a\u00020\u00082\u000c\u00103\u001a\u0008\u0012\u0004\u0012\u00020\n0\u00152\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u000c\u00105\u001a\u0008\u0012\u0004\u0012\u00020\n0\u0015H\u0002\u00a2\u0006\u0004\u0008P\u0010QR\u0014\u0010S\u001a\u00020R8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008S\u0010TR\u0017\u0010V\u001a\u00020U8\u0006\u00a2\u0006\u000c\n\u0004\u0008V\u0010W\u001a\u0004\u0008X\u0010YR\u001c\u0010\\\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010[0Z8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\\\u0010]R\u001f\u0010_\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010[0^8\u0006\u00a2\u0006\u000c\n\u0004\u0008_\u0010`\u001a\u0004\u0008a\u0010bR\u001c\u0010d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010c0Z8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008d\u0010]R\u001f\u0010e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010c0^8\u0006\u00a2\u0006\u000c\n\u0004\u0008e\u0010`\u001a\u0004\u0008f\u0010bR\u001c\u0010h\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010g0Z8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008h\u0010]R\u001f\u0010i\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010g0^8\u0006\u00a2\u0006\u000c\n\u0004\u0008i\u0010`\u001a\u0004\u0008j\u0010b\u00a8\u0006m"
    }
    d2 = {
        "Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;",
        "Landroidx/lifecycle/AndroidViewModel;",
        "Landroid/app/Application;",
        "application",
        "<init>",
        "(Landroid/app/Application;)V",
        "LSa/w;",
        "selection",
        "",
        "selected",
        "",
        "showSelectionDialog",
        "(LSa/w;Ljava/lang/String;)V",
        "dismissSelectionDialog",
        "()V",
        "LSa/H;",
        "textInput",
        "initialValue",
        "showTextInputDialog",
        "(LSa/H;Ljava/lang/String;)V",
        "dismissTextInputDialog",
        "Lkotlin/Function0;",
        "onChromecastAppIdClicked",
        "Lkotlin/Function1;",
        "",
        "onChromecastAllTypesToggled",
        "onAudioFlavorListClicked",
        "onRandomAudioFlavorToggled",
        "onBitStreamSwitchingToggled",
        "onHlsAlwaysToggled",
        "onDefaultBandwidthMeterToggled",
        "onExperimentalAdaptiveTrackToggled",
        "onKillMusicServiceClicked",
        "onInternalFeaturesClicked",
        "onDumpDbClicked",
        "onPafFileToggled",
        "onCaptureLogsClicked",
        "onForceDataSaverToggled",
        "onCrashAppleMusicClicked",
        "onLibraryLoggerToggled",
        "onLibraryAuditToggled",
        "onDeveloperTokenClicked",
        "onPrestoAppIdClicked",
        "onIdmsEnvClicked",
        "onAmsHeartbeatClicked",
        "onCpuLoggingWhenBackgroundedToggled",
        "onMockNearbyLocationClicked",
        "onWhatsNewClicked",
        "onInappBannerClicked",
        "onSonosUiClicked",
        "onConsumptionUiClicked",
        "onJingleIpClicked",
        "onLeakCanaryToggled",
        "onGuidClicked",
        "onApnsEnvironmentClicked",
        "Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences$FlavorSelection;",
        "flavorSelection",
        "isDumpDbInProgress",
        "bitStreamSwitchingEnabled",
        "hlsAlwaysEnabled",
        "useDefaultBandwidthMeter",
        "experimentalAdaptiveTrackEnabled",
        "pafFileEnabled",
        "guid",
        "applicationUid",
        "",
        "Lcom/apple/android/music/settings2/model/b;",
        "getPreferenceItems",
        "(Loi/a;Loi/l;Loi/a;Loi/l;Loi/l;Loi/l;Loi/l;Loi/l;Loi/a;Loi/a;Loi/a;Loi/l;Loi/a;Loi/l;Loi/a;Loi/l;Loi/l;Loi/a;Loi/a;Loi/a;Loi/a;Loi/l;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/l;Loi/a;Loi/a;Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences$FlavorSelection;ZZZZZZLjava/lang/String;Ljava/lang/String;)Ljava/util/List;",
        "Lcom/apple/android/music/settings2/model/b$a;",
        "getApnsCategory",
        "(Loi/a;)Lcom/apple/android/music/settings2/model/b$a;",
        "getChromecastCategory",
        "(Loi/a;Loi/l;)Lcom/apple/android/music/settings2/model/b$a;",
        "getPlaybackCategory",
        "(Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences$FlavorSelection;ZZZZLoi/l;Loi/a;Loi/l;Loi/l;Loi/l;Loi/l;Loi/a;)Lcom/apple/android/music/settings2/model/b$a;",
        "getForceValuesCategory",
        "(ZZLoi/a;Loi/a;Loi/l;Loi/a;Loi/l;Loi/a;Loi/l;Loi/l;Loi/a;Loi/a;Loi/a;Loi/a;Loi/l;Loi/a;)Lcom/apple/android/music/settings2/model/b$a;",
        "getShortcutsCategory",
        "(Loi/a;Loi/a;Loi/a;Loi/a;)Lcom/apple/android/music/settings2/model/b$a;",
        "getMiscellaneousCategory",
        "(Ljava/lang/String;Ljava/lang/String;Loi/a;Loi/l;Loi/a;)Lcom/apple/android/music/settings2/model/b$a;",
        "Lcom/apple/android/music/AppleMusicApplication;",
        "appleMusicApplication",
        "Lcom/apple/android/music/AppleMusicApplication;",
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
        "LSa/x;",
        "_selectionDialog",
        "selectionDialog",
        "getSelectionDialog",
        "LSa/I;",
        "_textInputDialog",
        "textInputDialog",
        "getTextInputDialog",
        "Companion",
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

.field public static final Companion:Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel$b;

.field private static final TAG:Ljava/lang/String; = "InternalDebugSettingsViewModel"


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

.field private final _selectionDialog:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "LSa/x;",
            ">;"
        }
    .end annotation
.end field

.field private final _textInputDialog:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "LSa/I;",
            ">;"
        }
    .end annotation
.end field

.field private final appleMusicApplication:Lcom/apple/android/music/AppleMusicApplication;

.field private final preferencesStateFlow:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "LO2/e;",
            ">;"
        }
    .end annotation
.end field

.field private final selectionDialog:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "LSa/x;",
            ">;"
        }
    .end annotation
.end field

.field private final settingsManager:Lja/E0;

.field private final textInputDialog:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "LSa/I;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel$b;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->Companion:Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel$b;

    .line 7
    .line 8
    return-void
.end method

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
    iput-object p1, p0, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->appleMusicApplication:Lcom/apple/android/music/AppleMusicApplication;

    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/apple/android/music/AppleMusicApplication;->e()Lja/E0;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iput-object p1, p0, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->settingsManager:Lja/E0;

    .line 18
    .line 19
    const/4 p1, 0x0

    .line 20
    invoke-static {p1}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iput-object v0, p0, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->_preferencesStateFlow:LQj/j0;

    .line 25
    .line 26
    invoke-static {v0}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iput-object v0, p0, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->preferencesStateFlow:LQj/x0;

    .line 31
    .line 32
    invoke-static {p1}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    iput-object v0, p0, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->_selectionDialog:LQj/j0;

    .line 37
    .line 38
    invoke-static {v0}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    iput-object v0, p0, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->selectionDialog:LQj/x0;

    .line 43
    .line 44
    invoke-static {p1}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    iput-object v0, p0, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->_textInputDialog:LQj/j0;

    .line 49
    .line 50
    invoke-static {v0}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    iput-object v0, p0, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->textInputDialog:LQj/x0;

    .line 55
    .line 56
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    new-instance v1, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel$a;

    .line 61
    .line 62
    invoke-direct {v1, p0, p1}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel$a;-><init>(Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 63
    .line 64
    .line 65
    const/4 p0, 0x3

    .line 66
    invoke-static {v0, p1, p1, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 67
    .line 68
    .line 69
    return-void
.end method

.method public static synthetic A()Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->getPreferenceItems$lambda$14()Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic B(Z)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->getPreferenceItems$lambda$5(Z)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic C(Z)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->getPreferenceItems$lambda$6(Z)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic D()Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->getPreferenceItems$lambda$25()Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic E()Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->getPreferenceItems$lambda$17()Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic a()Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->getPreferenceItems$lambda$27()Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static final synthetic access$get_preferencesStateFlow$p(Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;)LQj/j0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->_preferencesStateFlow:LQj/j0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b(Z)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->getPreferenceItems$lambda$11(Z)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c()Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->getPreferenceItems$lambda$26()Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic d()Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->getPreferenceItems$lambda$23()Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic e(Z)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->getPreferenceItems$lambda$4(Z)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic f()Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->getPreferenceItems$lambda$12()Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic g()Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->getPreferenceItems$lambda$0()Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private final getApnsCategory(Loi/a;)Lcom/apple/android/music/settings2/model/b$a;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)",
            "Lcom/apple/android/music/settings2/model/b$a;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/android/music/settings2/model/b$a;

    .line 2
    .line 3
    const v1, 0x7f1403db

    .line 4
    .line 5
    .line 6
    const-string v2, "getString(...)"

    .line 7
    .line 8
    invoke-static {p0, v1, v2}, LJ3/C;->f(Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const v3, 0x7f1403b2

    .line 13
    .line 14
    .line 15
    invoke-static {p0, v3, v2}, LJ3/C;->f(Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v5

    .line 19
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    invoke-virtual {v3}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    const v4, 0x7f1403b6

    .line 28
    .line 29
    .line 30
    invoke-virtual {v3, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v6

    .line 34
    new-instance v4, Lcom/apple/android/music/settings2/model/b$b$b;

    .line 35
    .line 36
    const/4 v8, 0x0

    .line 37
    const/4 v9, 0x0

    .line 38
    const/4 v7, 0x0

    .line 39
    const/16 v11, 0x17a

    .line 40
    .line 41
    move-object v10, p1

    .line 42
    invoke-direct/range {v4 .. v11}, Lcom/apple/android/music/settings2/model/b$b$b;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LSa/M;Loi/a;I)V

    .line 43
    .line 44
    .line 45
    const p1, 0x7f1403c4

    .line 46
    .line 47
    .line 48
    invoke-static {p0, p1, v2}, LJ3/C;->f(Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v7

    .line 52
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    const p1, 0x7f1403c5

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v8

    .line 67
    new-instance v6, LSa/N;

    .line 68
    .line 69
    sget-object p0, Lja/B;->h:LO2/e$a;

    .line 70
    .line 71
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 72
    .line 73
    invoke-direct {v6, p0, p1}, LSa/N;-><init>(LO2/e$a;Ljava/lang/Boolean;)V

    .line 74
    .line 75
    .line 76
    new-instance v5, Lcom/apple/android/music/settings2/model/b$b$i;

    .line 77
    .line 78
    const/16 v10, 0x18

    .line 79
    .line 80
    const/4 v9, 0x0

    .line 81
    invoke-direct/range {v5 .. v10}, Lcom/apple/android/music/settings2/model/b$b$i;-><init>(LSa/N;Ljava/lang/String;Ljava/lang/String;Loi/l;I)V

    .line 82
    .line 83
    .line 84
    const/4 p0, 0x2

    .line 85
    new-array p0, p0, [Lcom/apple/android/music/settings2/model/b$b;

    .line 86
    .line 87
    const/4 p1, 0x0

    .line 88
    aput-object v4, p0, p1

    .line 89
    .line 90
    const/4 p1, 0x1

    .line 91
    aput-object v5, p0, p1

    .line 92
    .line 93
    invoke-static {p0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    const/16 p1, 0x3a

    .line 98
    .line 99
    const/4 v2, 0x0

    .line 100
    invoke-direct {v0, v1, p0, v2, p1}, Lcom/apple/android/music/settings2/model/b$a;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/CharSequence;I)V

    .line 101
    .line 102
    .line 103
    return-object v0
.end method

.method private final getChromecastCategory(Loi/a;Loi/l;)Lcom/apple/android/music/settings2/model/b$a;
    .locals 12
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
            "Lcom/apple/android/music/settings2/model/b$a;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/android/music/settings2/model/b$a;

    .line 2
    .line 3
    const v1, 0x7f1403dc

    .line 4
    .line 5
    .line 6
    const-string v2, "getString(...)"

    .line 7
    .line 8
    invoke-static {p0, v1, v2}, LJ3/C;->f(Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const v3, 0x7f1403bb

    .line 13
    .line 14
    .line 15
    invoke-static {p0, v3, v2}, LJ3/C;->f(Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v5

    .line 19
    new-instance v4, Lcom/apple/android/music/settings2/model/b$b$b;

    .line 20
    .line 21
    const/4 v8, 0x0

    .line 22
    const/4 v9, 0x0

    .line 23
    const/4 v6, 0x0

    .line 24
    const/4 v7, 0x0

    .line 25
    const/16 v11, 0x17e

    .line 26
    .line 27
    move-object v10, p1

    .line 28
    invoke-direct/range {v4 .. v11}, Lcom/apple/android/music/settings2/model/b$b$b;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LSa/M;Loi/a;I)V

    .line 29
    .line 30
    .line 31
    const p1, 0x7f1403c8

    .line 32
    .line 33
    .line 34
    invoke-static {p0, p1, v2}, LJ3/C;->f(Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v7

    .line 38
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    const v3, 0x7f1403c9

    .line 47
    .line 48
    .line 49
    invoke-virtual {p1, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v8

    .line 53
    new-instance v6, LSa/N;

    .line 54
    .line 55
    sget-object p1, Lja/B;->c:LO2/e$a;

    .line 56
    .line 57
    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 58
    .line 59
    invoke-direct {v6, p1, v3}, LSa/N;-><init>(LO2/e$a;Ljava/lang/Boolean;)V

    .line 60
    .line 61
    .line 62
    new-instance v5, Lcom/apple/android/music/settings2/model/b$b$i;

    .line 63
    .line 64
    const/16 v10, 0x18

    .line 65
    .line 66
    const/4 v9, 0x0

    .line 67
    invoke-direct/range {v5 .. v10}, Lcom/apple/android/music/settings2/model/b$b$i;-><init>(LSa/N;Ljava/lang/String;Ljava/lang/String;Loi/l;I)V

    .line 68
    .line 69
    .line 70
    const p1, 0x7f1403c6

    .line 71
    .line 72
    .line 73
    invoke-static {p0, p1, v2}, LJ3/C;->f(Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v8

    .line 77
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    const p1, 0x7f1403c7

    .line 86
    .line 87
    .line 88
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v9

    .line 92
    new-instance v7, LSa/N;

    .line 93
    .line 94
    sget-object p0, Lja/B;->b:LO2/e$a;

    .line 95
    .line 96
    invoke-direct {v7, p0, v3}, LSa/N;-><init>(LO2/e$a;Ljava/lang/Boolean;)V

    .line 97
    .line 98
    .line 99
    new-instance v6, Lcom/apple/android/music/settings2/model/b$b$i;

    .line 100
    .line 101
    const/16 v11, 0x8

    .line 102
    .line 103
    move-object v10, p2

    .line 104
    invoke-direct/range {v6 .. v11}, Lcom/apple/android/music/settings2/model/b$b$i;-><init>(LSa/N;Ljava/lang/String;Ljava/lang/String;Loi/l;I)V

    .line 105
    .line 106
    .line 107
    const/4 p0, 0x3

    .line 108
    new-array p0, p0, [Lcom/apple/android/music/settings2/model/b$b;

    .line 109
    .line 110
    const/4 p1, 0x0

    .line 111
    aput-object v4, p0, p1

    .line 112
    .line 113
    const/4 p1, 0x1

    .line 114
    aput-object v5, p0, p1

    .line 115
    .line 116
    const/4 p1, 0x2

    .line 117
    aput-object v6, p0, p1

    .line 118
    .line 119
    invoke-static {p0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 120
    .line 121
    .line 122
    move-result-object p0

    .line 123
    const/16 p1, 0x3a

    .line 124
    .line 125
    const/4 p2, 0x0

    .line 126
    invoke-direct {v0, v1, p0, p2, p1}, Lcom/apple/android/music/settings2/model/b$a;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/CharSequence;I)V

    .line 127
    .line 128
    .line 129
    return-object v0
.end method

.method private final getForceValuesCategory(ZZLoi/a;Loi/a;Loi/l;Loi/a;Loi/l;Loi/a;Loi/l;Loi/l;Loi/a;Loi/a;Loi/a;Loi/a;Loi/l;Loi/a;)Lcom/apple/android/music/settings2/model/b$a;
    .locals 26
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ZZ",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)",
            "Lcom/apple/android/music/settings2/model/b$a;"
        }
    .end annotation

    move-object/from16 v0, p0

    .line 1
    new-instance v1, Lcom/apple/android/music/settings2/model/b$a;

    const v2, 0x7f1403de

    .line 2
    const-string v3, "getString(...)"

    .line 3
    invoke-static {v0, v2, v3}, LJ3/C;->f(Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const v4, 0x7f1403f3

    .line 4
    invoke-static {v0, v4, v3}, LJ3/C;->f(Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    move-result-object v6

    .line 5
    new-instance v5, Lcom/apple/android/music/settings2/model/b$b$b;

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/16 v12, 0x17e

    move-object/from16 v11, p3

    invoke-direct/range {v5 .. v12}, Lcom/apple/android/music/settings2/model/b$b$b;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LSa/M;Loi/a;I)V

    .line 6
    new-instance v6, Lcom/apple/android/music/settings2/model/b$b$b;

    const v4, 0x7f1403a0

    .line 7
    invoke-static {v0, v4, v3}, LJ3/C;->f(Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    move-result-object v7

    if-eqz p2, :cond_0

    .line 8
    invoke-virtual {v0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    move-result-object v8

    .line 9
    invoke-virtual {v8}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v8

    const v9, 0x7f14039f

    invoke-virtual {v8, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v8

    goto :goto_0

    :cond_0
    const/4 v8, 0x0

    :goto_0
    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v9, 0x0

    const/16 v13, 0x1fa

    move-object/from16 v12, p4

    .line 10
    invoke-direct/range {v6 .. v13}, Lcom/apple/android/music/settings2/model/b$b$b;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LSa/M;Loi/a;I)V

    const v7, 0x7f1403fd

    .line 11
    invoke-static {v0, v7, v3}, LJ3/C;->f(Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    move-result-object v10

    .line 12
    new-instance v8, Lcom/apple/android/music/settings2/model/b$b$e;

    const/4 v12, 0x0

    const/16 v14, 0xc

    move/from16 v9, p1

    move-object/from16 v13, p5

    invoke-direct/range {v8 .. v14}, Lcom/apple/android/music/settings2/model/b$b$e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLoi/l;I)V

    .line 13
    new-instance v9, Lcom/apple/android/music/settings2/model/b$b$b;

    const v7, 0x7f1403b7

    .line 14
    invoke-static {v0, v7, v3}, LJ3/C;->f(Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    move-result-object v10

    .line 15
    invoke-virtual {v0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    move-result-object v7

    .line 16
    invoke-virtual {v7}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v7

    const v11, 0x7f1403ba

    invoke-virtual {v7, v11}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v11

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/16 v16, 0x1fa

    move-object/from16 v15, p6

    .line 17
    invoke-direct/range {v9 .. v16}, Lcom/apple/android/music/settings2/model/b$b$b;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LSa/M;Loi/a;I)V

    const v7, 0x7f1403f2

    .line 18
    invoke-static {v0, v7, v3}, LJ3/C;->f(Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    move-result-object v7

    .line 19
    new-instance v10, LSa/N;

    .line 20
    sget-object v11, Lja/c;->a:Lja/c;

    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    sget-object v11, Lja/c;->N:LO2/e$a;

    .line 22
    sget-object v12, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 23
    invoke-direct {v10, v11, v12}, LSa/N;-><init>(LO2/e$a;Ljava/lang/Boolean;)V

    .line 24
    new-instance v11, Lcom/apple/android/music/settings2/model/b$b$i;

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/16 v15, 0x1c

    move-object/from16 p3, v7

    move-object/from16 p2, v10

    move-object/from16 p1, v11

    move-object/from16 p4, v13

    move-object/from16 p5, v14

    move/from16 p6, v15

    invoke-direct/range {p1 .. p6}, Lcom/apple/android/music/settings2/model/b$b$i;-><init>(LSa/N;Ljava/lang/String;Ljava/lang/String;Loi/l;I)V

    move-object/from16 v7, p1

    const v10, 0x7f140401

    .line 25
    invoke-static {v0, v10, v3}, LJ3/C;->f(Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    move-result-object v10

    .line 26
    new-instance v11, LSa/N;

    .line 27
    sget-object v13, Lja/B;->j:LO2/e$a;

    .line 28
    invoke-direct {v11, v13, v12}, LSa/N;-><init>(LO2/e$a;Ljava/lang/Boolean;)V

    .line 29
    new-instance v13, Lcom/apple/android/music/settings2/model/b$b$i;

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x1c

    move-object/from16 p3, v10

    move-object/from16 p2, v11

    move-object/from16 p1, v13

    move-object/from16 p4, v14

    move-object/from16 p5, v15

    move/from16 p6, v16

    invoke-direct/range {p1 .. p6}, Lcom/apple/android/music/settings2/model/b$b$i;-><init>(LSa/N;Ljava/lang/String;Ljava/lang/String;Loi/l;I)V

    move-object/from16 v10, p1

    const v11, 0x7f1403f1

    .line 30
    invoke-static {v0, v11, v3}, LJ3/C;->f(Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    move-result-object v11

    .line 31
    new-instance v13, LSa/N;

    .line 32
    sget-object v14, Lja/B;->n:LO2/e$a;

    .line 33
    invoke-direct {v13, v14, v12}, LSa/N;-><init>(LO2/e$a;Ljava/lang/Boolean;)V

    .line 34
    new-instance v14, Lcom/apple/android/music/settings2/model/b$b$i;

    const/16 v15, 0xc

    const/16 v16, 0x0

    move-object/from16 p5, p7

    move-object/from16 p3, v11

    move-object/from16 p2, v13

    move-object/from16 p1, v14

    move/from16 p6, v15

    move-object/from16 p4, v16

    invoke-direct/range {p1 .. p6}, Lcom/apple/android/music/settings2/model/b$b$i;-><init>(LSa/N;Ljava/lang/String;Ljava/lang/String;Loi/l;I)V

    move-object/from16 v11, p1

    .line 35
    new-instance v13, Lcom/apple/android/music/settings2/model/b$b$b;

    const v14, 0x7f1403e5

    .line 36
    invoke-static {v0, v14, v3}, LJ3/C;->f(Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    move-result-object v14

    .line 37
    invoke-virtual {v0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    move-result-object v15

    .line 38
    invoke-virtual {v15}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v15

    const v4, 0x7f1403e6

    invoke-virtual {v15, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v15

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v16, 0x0

    const/16 v20, 0x1fa

    move-object/from16 v19, p8

    .line 39
    invoke-direct/range {v13 .. v20}, Lcom/apple/android/music/settings2/model/b$b$b;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LSa/M;Loi/a;I)V

    const v4, 0x7f1403f8

    .line 40
    invoke-static {v0, v4, v3}, LJ3/C;->f(Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    move-result-object v16

    .line 41
    new-instance v15, LSa/N;

    .line 42
    sget-object v4, Lja/Y;->a:Lja/Y;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    sget-object v4, Lja/Y;->e:LO2/e$a;

    .line 44
    sget-object v14, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 45
    invoke-direct {v15, v4, v14}, LSa/N;-><init>(LO2/e$a;Ljava/lang/Boolean;)V

    .line 46
    new-instance v14, Lcom/apple/android/music/settings2/model/b$b$i;

    const/16 v19, 0xc

    const/16 v17, 0x0

    move-object/from16 v18, p9

    invoke-direct/range {v14 .. v19}, Lcom/apple/android/music/settings2/model/b$b$i;-><init>(LSa/N;Ljava/lang/String;Ljava/lang/String;Loi/l;I)V

    const v4, 0x7f1403fa

    .line 47
    invoke-static {v0, v4, v3}, LJ3/C;->f(Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    move-result-object v4

    .line 48
    new-instance v15, LSa/N;

    move-object/from16 p6, v4

    .line 49
    sget-object v4, Lja/B;->p:LO2/e$a;

    .line 50
    invoke-direct {v15, v4, v12}, LSa/N;-><init>(LO2/e$a;Ljava/lang/Boolean;)V

    .line 51
    new-instance v4, Lcom/apple/android/music/settings2/model/b$b$i;

    const/16 v16, 0xc

    const/16 v17, 0x0

    move-object/from16 p8, p10

    move-object/from16 p4, v4

    move-object/from16 p5, v15

    move/from16 p9, v16

    move-object/from16 p7, v17

    invoke-direct/range {p4 .. p9}, Lcom/apple/android/music/settings2/model/b$b$i;-><init>(LSa/N;Ljava/lang/String;Ljava/lang/String;Loi/l;I)V

    .line 52
    new-instance v15, Lcom/apple/android/music/settings2/model/b$b$b;

    const v4, 0x7f1403e7

    .line 53
    invoke-static {v0, v4, v3}, LJ3/C;->f(Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    move-result-object v16

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v18, 0x0

    const/16 v22, 0x1fe

    move-object/from16 v21, p11

    .line 54
    invoke-direct/range {v15 .. v22}, Lcom/apple/android/music/settings2/model/b$b$b;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LSa/M;Loi/a;I)V

    const v4, 0x7f140402

    .line 55
    invoke-static {v0, v4, v3}, LJ3/C;->f(Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    move-result-object v4

    move-object/from16 p7, v4

    .line 56
    new-instance v4, LSa/N;

    .line 57
    sget-object v16, Lja/M0;->a:Lja/M0;

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object/from16 v16, v5

    .line 58
    sget-object v5, Lja/M0;->b:LO2/e$a;

    .line 59
    invoke-direct {v4, v5, v12}, LSa/N;-><init>(LO2/e$a;Ljava/lang/Boolean;)V

    .line 60
    new-instance v5, Lcom/apple/android/music/settings2/model/b$b$i;

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x1c

    move-object/from16 p6, v4

    move-object/from16 p5, v5

    move-object/from16 p8, v17

    move-object/from16 p9, v18

    move/from16 p10, v19

    invoke-direct/range {p5 .. p10}, Lcom/apple/android/music/settings2/model/b$b$i;-><init>(LSa/N;Ljava/lang/String;Ljava/lang/String;Loi/l;I)V

    move-object/from16 v4, p5

    const v5, 0x7f1403b1

    .line 61
    invoke-static {v0, v5, v3}, LJ3/C;->f(Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    move-result-object v5

    move-object/from16 p1, v4

    .line 62
    new-instance v4, LSa/N;

    move-object/from16 p7, v5

    .line 63
    sget-object v5, Lja/B;->x:LO2/e$a;

    .line 64
    invoke-direct {v4, v5, v12}, LSa/N;-><init>(LO2/e$a;Ljava/lang/Boolean;)V

    .line 65
    new-instance v5, Lcom/apple/android/music/settings2/model/b$b$i;

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x1c

    move-object/from16 p6, v4

    move-object/from16 p5, v5

    move-object/from16 p8, v17

    move-object/from16 p9, v18

    move/from16 p10, v19

    invoke-direct/range {p5 .. p10}, Lcom/apple/android/music/settings2/model/b$b$i;-><init>(LSa/N;Ljava/lang/String;Ljava/lang/String;Loi/l;I)V

    move-object/from16 v4, p5

    const v5, 0x7f1403d2

    .line 66
    invoke-static {v0, v5, v3}, LJ3/C;->f(Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    move-result-object v18

    .line 67
    new-instance v17, Lcom/apple/android/music/settings2/model/b$b$b;

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v24, 0x17e

    move-object/from16 v23, p12

    invoke-direct/range {v17 .. v24}, Lcom/apple/android/music/settings2/model/b$b$b;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LSa/M;Loi/a;I)V

    const v5, 0x7f1403cd

    .line 68
    invoke-static {v0, v5, v3}, LJ3/C;->f(Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    move-result-object v5

    .line 69
    new-instance v18, Lcom/apple/android/music/settings2/model/b$b$b;

    const/16 v20, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x17e

    move-object/from16 p11, p13

    move-object/from16 p6, v5

    move-object/from16 p5, v18

    move-object/from16 p9, v19

    move-object/from16 p10, v20

    move-object/from16 p7, v21

    move/from16 p8, v22

    move/from16 p12, v23

    invoke-direct/range {p5 .. p12}, Lcom/apple/android/music/settings2/model/b$b$b;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LSa/M;Loi/a;I)V

    move-object/from16 v5, p5

    .line 70
    new-instance v18, Lcom/apple/android/music/settings2/model/b$b$b;

    move-object/from16 p2, v4

    const v4, 0x7f1403d1

    .line 71
    invoke-static {v0, v4, v3}, LJ3/C;->f(Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const/16 v23, 0x1fe

    move-object/from16 p11, p14

    move-object/from16 p6, v4

    move-object/from16 p5, v18

    move/from16 p12, v23

    .line 72
    invoke-direct/range {p5 .. p12}, Lcom/apple/android/music/settings2/model/b$b$b;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LSa/M;Loi/a;I)V

    const v4, 0x7f1403e4

    .line 73
    invoke-static {v0, v4, v3}, LJ3/C;->f(Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    move-result-object v4

    move-object/from16 p8, v4

    .line 74
    new-instance v4, LSa/N;

    move-object/from16 p12, v5

    .line 75
    sget-object v5, Lja/B;->e:LO2/e$a;

    .line 76
    invoke-direct {v4, v5, v12}, LSa/N;-><init>(LO2/e$a;Ljava/lang/Boolean;)V

    .line 77
    new-instance v5, Lcom/apple/android/music/settings2/model/b$b$i;

    const/16 v18, 0xc

    const/16 v19, 0x0

    move-object/from16 p10, p15

    move-object/from16 p7, v4

    move-object/from16 p6, v5

    move/from16 p11, v18

    move-object/from16 p9, v19

    invoke-direct/range {p6 .. p11}, Lcom/apple/android/music/settings2/model/b$b$i;-><init>(LSa/N;Ljava/lang/String;Ljava/lang/String;Loi/l;I)V

    move-object/from16 v4, p6

    const v5, 0x7f1403eb

    .line 78
    invoke-static {v0, v5, v3}, LJ3/C;->f(Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    move-result-object v5

    .line 79
    new-instance v0, LSa/N;

    move-object/from16 p13, v4

    .line 80
    sget-object v4, Lja/B;->r:LO2/e$a;

    .line 81
    invoke-direct {v0, v4, v12}, LSa/N;-><init>(LO2/e$a;Ljava/lang/Boolean;)V

    .line 82
    new-instance v4, Lcom/apple/android/music/settings2/model/b$b$i;

    const/4 v12, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x1c

    move-object/from16 p7, v0

    move-object/from16 p6, v4

    move-object/from16 p8, v5

    move-object/from16 p9, v12

    move-object/from16 p10, v18

    move/from16 p11, v19

    invoke-direct/range {p6 .. p11}, Lcom/apple/android/music/settings2/model/b$b$i;-><init>(LSa/N;Ljava/lang/String;Ljava/lang/String;Loi/l;I)V

    move-object/from16 v0, p6

    .line 83
    new-instance v18, Lcom/apple/android/music/settings2/model/b$b$b;

    .line 84
    invoke-virtual/range {p0 .. p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    move-result-object v4

    .line 85
    invoke-virtual {v4}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v4

    const v5, 0x7f1403fb

    invoke-virtual {v4, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 86
    invoke-virtual/range {p0 .. p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    move-result-object v3

    .line 87
    invoke-virtual {v3}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v3

    const v5, 0x7f1403fc

    invoke-virtual {v3, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v20

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v21, 0x0

    const/16 v25, 0x1fa

    move-object/from16 v24, p16

    move-object/from16 v19, v4

    .line 88
    invoke-direct/range {v18 .. v25}, Lcom/apple/android/music/settings2/model/b$b$b;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LSa/M;Loi/a;I)V

    const/16 v3, 0x13

    new-array v3, v3, [Lcom/apple/android/music/settings2/model/b$b;

    const/4 v4, 0x0

    aput-object v16, v3, v4

    const/4 v4, 0x1

    aput-object v6, v3, v4

    const/4 v4, 0x2

    aput-object v8, v3, v4

    const/4 v4, 0x3

    aput-object v9, v3, v4

    const/4 v4, 0x4

    aput-object v7, v3, v4

    const/4 v4, 0x5

    aput-object v10, v3, v4

    const/4 v4, 0x6

    aput-object v11, v3, v4

    const/4 v4, 0x7

    aput-object v13, v3, v4

    const/16 v4, 0x8

    aput-object v14, v3, v4

    const/16 v4, 0x9

    aput-object p4, v3, v4

    const/16 v4, 0xa

    aput-object v15, v3, v4

    const/16 v4, 0xb

    aput-object p1, v3, v4

    const/16 v4, 0xc

    aput-object p2, v3, v4

    const/16 v4, 0xd

    aput-object v17, v3, v4

    const/16 v4, 0xe

    aput-object p12, v3, v4

    const/16 v4, 0xf

    aput-object p5, v3, v4

    const/16 v4, 0x10

    aput-object p13, v3, v4

    const/16 v4, 0x11

    aput-object v0, v3, v4

    const/16 v0, 0x12

    aput-object v18, v3, v0

    .line 89
    invoke-static {v3}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    const/16 v3, 0x3a

    const/4 v4, 0x0

    .line 90
    invoke-direct {v1, v2, v0, v4, v3}, Lcom/apple/android/music/settings2/model/b$a;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/CharSequence;I)V

    return-object v1
.end method

.method private final getMiscellaneousCategory(Ljava/lang/String;Ljava/lang/String;Loi/a;Loi/l;Loi/a;)Lcom/apple/android/music/settings2/model/b$a;
    .locals 23
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)",
            "Lcom/apple/android/music/settings2/model/b$a;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-virtual/range {p2 .. p2}, Ljava/lang/String;->length()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const v2, 0x7f1403d4

    .line 8
    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    :goto_0
    move-object v3, v1

    .line 25
    goto :goto_1

    .line 26
    :cond_0
    invoke-virtual {v0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    const-string v2, ": "

    .line 39
    .line 40
    move-object/from16 v3, p2

    .line 41
    .line 42
    invoke-static {v1, v2, v3}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    goto :goto_0

    .line 47
    :goto_1
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    new-instance v1, Lcom/apple/android/music/settings2/model/b$a;

    .line 51
    .line 52
    const v2, 0x7f1403df

    .line 53
    .line 54
    .line 55
    const-string v10, "getString(...)"

    .line 56
    .line 57
    invoke-static {v0, v2, v10}, LJ3/C;->f(Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v11

    .line 61
    const v2, 0x7f1403f6

    .line 62
    .line 63
    .line 64
    invoke-static {v0, v2, v10}, LJ3/C;->f(Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v13

    .line 68
    new-instance v12, Lcom/apple/android/music/settings2/model/b$b$b;

    .line 69
    .line 70
    const/16 v16, 0x0

    .line 71
    .line 72
    const/16 v17, 0x0

    .line 73
    .line 74
    const/4 v14, 0x0

    .line 75
    const/4 v15, 0x0

    .line 76
    const/16 v19, 0x17e

    .line 77
    .line 78
    move-object/from16 v18, p3

    .line 79
    .line 80
    invoke-direct/range {v12 .. v19}, Lcom/apple/android/music/settings2/model/b$b$b;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LSa/M;Loi/a;I)V

    .line 81
    .line 82
    .line 83
    new-instance v2, Lcom/apple/android/music/settings2/model/b$b$b;

    .line 84
    .line 85
    const/4 v7, 0x0

    .line 86
    const/4 v8, 0x0

    .line 87
    const/4 v4, 0x0

    .line 88
    const/4 v5, 0x0

    .line 89
    const/4 v6, 0x0

    .line 90
    const/16 v9, 0x3f6

    .line 91
    .line 92
    invoke-direct/range {v2 .. v9}, Lcom/apple/android/music/settings2/model/b$b$b;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LSa/M;Loi/a;I)V

    .line 93
    .line 94
    .line 95
    const v3, 0x7f140b2a

    .line 96
    .line 97
    .line 98
    invoke-static {v0, v3, v10}, LJ3/C;->f(Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v6

    .line 102
    new-instance v5, LSa/N;

    .line 103
    .line 104
    sget-object v3, Lja/B;->z:LO2/e$a;

    .line 105
    .line 106
    sget-object v13, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 107
    .line 108
    invoke-direct {v5, v3, v13}, LSa/N;-><init>(LO2/e$a;Ljava/lang/Boolean;)V

    .line 109
    .line 110
    .line 111
    new-instance v4, Lcom/apple/android/music/settings2/model/b$b$i;

    .line 112
    .line 113
    const/16 v9, 0xc

    .line 114
    .line 115
    const/4 v7, 0x0

    .line 116
    move-object/from16 v8, p4

    .line 117
    .line 118
    invoke-direct/range {v4 .. v9}, Lcom/apple/android/music/settings2/model/b$b$i;-><init>(LSa/N;Ljava/lang/String;Ljava/lang/String;Loi/l;I)V

    .line 119
    .line 120
    .line 121
    const v3, 0x7f140b29

    .line 122
    .line 123
    .line 124
    invoke-static {v0, v3, v10}, LJ3/C;->f(Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v16

    .line 128
    invoke-virtual {v0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 129
    .line 130
    .line 131
    move-result-object v3

    .line 132
    invoke-virtual {v3}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 133
    .line 134
    .line 135
    move-result-object v3

    .line 136
    const v5, 0x7f1403e3

    .line 137
    .line 138
    .line 139
    invoke-virtual {v3, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v17

    .line 143
    new-instance v15, LSa/N;

    .line 144
    .line 145
    sget-object v3, Lja/B;->A:LO2/e$a;

    .line 146
    .line 147
    invoke-direct {v15, v3, v13}, LSa/N;-><init>(LO2/e$a;Ljava/lang/Boolean;)V

    .line 148
    .line 149
    .line 150
    new-instance v14, Lcom/apple/android/music/settings2/model/b$b$i;

    .line 151
    .line 152
    const/16 v19, 0x18

    .line 153
    .line 154
    const/16 v18, 0x0

    .line 155
    .line 156
    invoke-direct/range {v14 .. v19}, Lcom/apple/android/music/settings2/model/b$b$i;-><init>(LSa/N;Ljava/lang/String;Ljava/lang/String;Loi/l;I)V

    .line 157
    .line 158
    .line 159
    new-instance v15, Lcom/apple/android/music/settings2/model/b$b$b;

    .line 160
    .line 161
    const v3, 0x7f1403e8

    .line 162
    .line 163
    .line 164
    invoke-static {v0, v3, v10}, LJ3/C;->f(Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v16

    .line 168
    const/16 v19, 0x0

    .line 169
    .line 170
    const/16 v20, 0x0

    .line 171
    .line 172
    const/16 v18, 0x0

    .line 173
    .line 174
    const/16 v22, 0x1fa

    .line 175
    .line 176
    move-object/from16 v17, p1

    .line 177
    .line 178
    move-object/from16 v21, p5

    .line 179
    .line 180
    invoke-direct/range {v15 .. v22}, Lcom/apple/android/music/settings2/model/b$b$b;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LSa/M;Loi/a;I)V

    .line 181
    .line 182
    .line 183
    const/4 v0, 0x5

    .line 184
    new-array v0, v0, [Lcom/apple/android/music/settings2/model/b$b;

    .line 185
    .line 186
    const/4 v3, 0x0

    .line 187
    aput-object v12, v0, v3

    .line 188
    .line 189
    const/4 v3, 0x1

    .line 190
    aput-object v2, v0, v3

    .line 191
    .line 192
    const/4 v2, 0x2

    .line 193
    aput-object v4, v0, v2

    .line 194
    .line 195
    const/4 v2, 0x3

    .line 196
    aput-object v14, v0, v2

    .line 197
    .line 198
    const/4 v2, 0x4

    .line 199
    aput-object v15, v0, v2

    .line 200
    .line 201
    invoke-static {v0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 202
    .line 203
    .line 204
    move-result-object v0

    .line 205
    const/16 v2, 0x3a

    .line 206
    .line 207
    const/4 v3, 0x0

    .line 208
    invoke-direct {v1, v11, v0, v3, v2}, Lcom/apple/android/music/settings2/model/b$a;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/CharSequence;I)V

    .line 209
    .line 210
    .line 211
    return-object v1
.end method

.method private final getPlaybackCategory(Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences$FlavorSelection;ZZZZLoi/l;Loi/a;Loi/l;Loi/l;Loi/l;Loi/l;Loi/a;)Lcom/apple/android/music/settings2/model/b$a;
    .locals 25
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences$FlavorSelection;",
            "ZZZZ",
            "Loi/l<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)",
            "Lcom/apple/android/music/settings2/model/b$a;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Enum;->ordinal()I

    .line 5
    .line 6
    .line 7
    move-result v2

    .line 8
    const/4 v3, 0x1

    .line 9
    if-lez v2, :cond_0

    .line 10
    .line 11
    move v5, v3

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move v5, v1

    .line 14
    :goto_0
    if-eqz v5, :cond_2

    .line 15
    .line 16
    invoke-virtual {v0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    const v4, 0x7f030002

    .line 29
    .line 30
    .line 31
    invoke-virtual {v2, v4}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    const-string v4, "getStringArray(...)"

    .line 36
    .line 37
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    invoke-virtual {v4}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 45
    .line 46
    .line 47
    move-result-object v4

    .line 48
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Enum;->ordinal()I

    .line 49
    .line 50
    .line 51
    move-result v6

    .line 52
    sub-int/2addr v6, v3

    .line 53
    if-ltz v6, :cond_1

    .line 54
    .line 55
    array-length v7, v2

    .line 56
    if-ge v6, v7, :cond_1

    .line 57
    .line 58
    aget-object v2, v2, v6

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_1
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    :goto_1
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    const v6, 0x7f1403d6

    .line 70
    .line 71
    .line 72
    invoke-virtual {v4, v6, v2}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    goto :goto_2

    .line 77
    :cond_2
    invoke-virtual {v0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    const v4, 0x7f1403d7

    .line 86
    .line 87
    .line 88
    invoke-virtual {v2, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    :goto_2
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    new-instance v12, Lcom/apple/android/music/settings2/model/b$a;

    .line 96
    .line 97
    const v4, 0x7f1403e0

    .line 98
    .line 99
    .line 100
    const-string v13, "getString(...)"

    .line 101
    .line 102
    invoke-static {v0, v4, v13}, LJ3/C;->f(Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v14

    .line 106
    const v4, 0x7f1403ff

    .line 107
    .line 108
    .line 109
    invoke-static {v0, v4, v13}, LJ3/C;->f(Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v6

    .line 113
    new-instance v4, Lcom/apple/android/music/settings2/model/b$b$e;

    .line 114
    .line 115
    const/4 v7, 0x0

    .line 116
    const/4 v8, 0x0

    .line 117
    const/16 v10, 0xc

    .line 118
    .line 119
    move-object/from16 v9, p6

    .line 120
    .line 121
    invoke-direct/range {v4 .. v10}, Lcom/apple/android/music/settings2/model/b$b$e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLoi/l;I)V

    .line 122
    .line 123
    .line 124
    move-object v15, v4

    .line 125
    const v4, 0x7f1403d5

    .line 126
    .line 127
    .line 128
    invoke-static {v0, v4, v13}, LJ3/C;->f(Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v4

    .line 132
    move v7, v5

    .line 133
    move-object v5, v4

    .line 134
    new-instance v4, Lcom/apple/android/music/settings2/model/b$b$b;

    .line 135
    .line 136
    const/4 v8, 0x0

    .line 137
    const/4 v9, 0x0

    .line 138
    const/16 v11, 0x172

    .line 139
    .line 140
    move-object/from16 v10, p7

    .line 141
    .line 142
    move-object v6, v2

    .line 143
    invoke-direct/range {v4 .. v11}, Lcom/apple/android/music/settings2/model/b$b$b;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LSa/M;Loi/a;I)V

    .line 144
    .line 145
    .line 146
    const v2, 0x7f1403da

    .line 147
    .line 148
    .line 149
    invoke-static {v0, v2, v13}, LJ3/C;->f(Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v7

    .line 153
    new-instance v5, Lcom/apple/android/music/settings2/model/b$b$e;

    .line 154
    .line 155
    const/4 v9, 0x0

    .line 156
    const/16 v11, 0xc

    .line 157
    .line 158
    move/from16 v6, p2

    .line 159
    .line 160
    move-object/from16 v10, p8

    .line 161
    .line 162
    invoke-direct/range {v5 .. v11}, Lcom/apple/android/music/settings2/model/b$b$e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLoi/l;I)V

    .line 163
    .line 164
    .line 165
    const v2, 0x7f1403cb

    .line 166
    .line 167
    .line 168
    invoke-static {v0, v2, v13}, LJ3/C;->f(Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v18

    .line 172
    new-instance v16, Lcom/apple/android/music/settings2/model/b$b$e;

    .line 173
    .line 174
    const/16 v19, 0x0

    .line 175
    .line 176
    const/16 v20, 0x0

    .line 177
    .line 178
    const/16 v22, 0xc

    .line 179
    .line 180
    move/from16 v17, p3

    .line 181
    .line 182
    move-object/from16 v21, p9

    .line 183
    .line 184
    invoke-direct/range {v16 .. v22}, Lcom/apple/android/music/settings2/model/b$b$e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLoi/l;I)V

    .line 185
    .line 186
    .line 187
    const v2, 0x7f140404

    .line 188
    .line 189
    .line 190
    invoke-static {v0, v2, v13}, LJ3/C;->f(Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v19

    .line 194
    new-instance v17, Lcom/apple/android/music/settings2/model/b$b$e;

    .line 195
    .line 196
    const/16 v20, 0x0

    .line 197
    .line 198
    const/16 v21, 0x0

    .line 199
    .line 200
    const/16 v23, 0xc

    .line 201
    .line 202
    move/from16 v18, p4

    .line 203
    .line 204
    move-object/from16 v22, p10

    .line 205
    .line 206
    invoke-direct/range {v17 .. v23}, Lcom/apple/android/music/settings2/model/b$b$e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLoi/l;I)V

    .line 207
    .line 208
    .line 209
    const v2, 0x7f1403ef

    .line 210
    .line 211
    .line 212
    invoke-static {v0, v2, v13}, LJ3/C;->f(Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object v20

    .line 216
    new-instance v18, Lcom/apple/android/music/settings2/model/b$b$e;

    .line 217
    .line 218
    const/16 v21, 0x0

    .line 219
    .line 220
    const/16 v22, 0x0

    .line 221
    .line 222
    const/16 v24, 0xc

    .line 223
    .line 224
    move/from16 v19, p5

    .line 225
    .line 226
    move-object/from16 v23, p11

    .line 227
    .line 228
    invoke-direct/range {v18 .. v24}, Lcom/apple/android/music/settings2/model/b$b$e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLoi/l;I)V

    .line 229
    .line 230
    .line 231
    const v2, 0x7f1403f0

    .line 232
    .line 233
    .line 234
    invoke-static {v0, v2, v13}, LJ3/C;->f(Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 235
    .line 236
    .line 237
    move-result-object v2

    .line 238
    new-instance v6, LSa/N;

    .line 239
    .line 240
    sget-object v7, Lja/J;->a:Lja/J;

    .line 241
    .line 242
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 243
    .line 244
    .line 245
    sget-object v7, Lja/J;->g:LO2/e$a;

    .line 246
    .line 247
    sget-object v8, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 248
    .line 249
    invoke-direct {v6, v7, v8}, LSa/N;-><init>(LO2/e$a;Ljava/lang/Boolean;)V

    .line 250
    .line 251
    .line 252
    new-instance v7, Lcom/apple/android/music/settings2/model/b$b$i;

    .line 253
    .line 254
    const/4 v8, 0x0

    .line 255
    const/4 v9, 0x0

    .line 256
    const/16 v10, 0x1c

    .line 257
    .line 258
    move-object/from16 p3, v2

    .line 259
    .line 260
    move-object/from16 p2, v6

    .line 261
    .line 262
    move-object/from16 p1, v7

    .line 263
    .line 264
    move-object/from16 p4, v8

    .line 265
    .line 266
    move-object/from16 p5, v9

    .line 267
    .line 268
    move/from16 p6, v10

    .line 269
    .line 270
    invoke-direct/range {p1 .. p6}, Lcom/apple/android/music/settings2/model/b$b$i;-><init>(LSa/N;Ljava/lang/String;Ljava/lang/String;Loi/l;I)V

    .line 271
    .line 272
    .line 273
    move-object/from16 v2, p1

    .line 274
    .line 275
    new-instance v6, Lcom/apple/android/music/settings2/model/b$b$b;

    .line 276
    .line 277
    const v7, 0x7f1403d3

    .line 278
    .line 279
    .line 280
    invoke-static {v0, v7, v13}, LJ3/C;->f(Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 281
    .line 282
    .line 283
    move-result-object v0

    .line 284
    const/4 v7, 0x0

    .line 285
    const/4 v10, 0x0

    .line 286
    const/16 v11, 0x1fe

    .line 287
    .line 288
    move-object/from16 p6, p12

    .line 289
    .line 290
    move-object/from16 p1, v0

    .line 291
    .line 292
    move-object/from16 p0, v6

    .line 293
    .line 294
    move-object/from16 p4, v7

    .line 295
    .line 296
    move-object/from16 p5, v8

    .line 297
    .line 298
    move-object/from16 p2, v9

    .line 299
    .line 300
    move/from16 p3, v10

    .line 301
    .line 302
    move/from16 p7, v11

    .line 303
    .line 304
    invoke-direct/range {p0 .. p7}, Lcom/apple/android/music/settings2/model/b$b$b;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LSa/M;Loi/a;I)V

    .line 305
    .line 306
    .line 307
    move-object/from16 v0, p0

    .line 308
    .line 309
    const/16 v6, 0x8

    .line 310
    .line 311
    new-array v6, v6, [Lcom/apple/android/music/settings2/model/b$b;

    .line 312
    .line 313
    aput-object v15, v6, v1

    .line 314
    .line 315
    aput-object v4, v6, v3

    .line 316
    .line 317
    const/4 v1, 0x2

    .line 318
    aput-object v5, v6, v1

    .line 319
    .line 320
    const/4 v1, 0x3

    .line 321
    aput-object v16, v6, v1

    .line 322
    .line 323
    const/4 v1, 0x4

    .line 324
    aput-object v17, v6, v1

    .line 325
    .line 326
    const/4 v1, 0x5

    .line 327
    aput-object v18, v6, v1

    .line 328
    .line 329
    const/4 v1, 0x6

    .line 330
    aput-object v2, v6, v1

    .line 331
    .line 332
    const/4 v1, 0x7

    .line 333
    aput-object v0, v6, v1

    .line 334
    .line 335
    invoke-static {v6}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 336
    .line 337
    .line 338
    move-result-object v0

    .line 339
    const/16 v1, 0x3a

    .line 340
    .line 341
    const/4 v2, 0x0

    .line 342
    invoke-direct {v12, v14, v0, v2, v1}, Lcom/apple/android/music/settings2/model/b$a;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/CharSequence;I)V

    .line 343
    .line 344
    .line 345
    return-object v12
.end method

.method public static synthetic getPreferenceItems$default(Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;Loi/a;Loi/l;Loi/a;Loi/l;Loi/l;Loi/l;Loi/l;Loi/l;Loi/a;Loi/a;Loi/a;Loi/l;Loi/a;Loi/l;Loi/a;Loi/l;Loi/l;Loi/a;Loi/a;Loi/a;Loi/a;Loi/l;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/l;Loi/a;Loi/a;Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences$FlavorSelection;ZZZZZZLjava/lang/String;Ljava/lang/String;IILjava/lang/Object;)Ljava/util/List;
    .locals 24

    move/from16 v0, p41

    move/from16 v1, p42

    and-int/lit8 v2, v0, 0x1

    if-eqz v2, :cond_0

    .line 1
    new-instance v2, LQa/a;

    const/4 v3, 0x2

    invoke-direct {v2, v3}, LQa/a;-><init>(I)V

    goto :goto_0

    :cond_0
    move-object/from16 v2, p1

    :goto_0
    and-int/lit8 v3, v0, 0x2

    if-eqz v3, :cond_1

    .line 2
    new-instance v3, LSa/y;

    const/4 v4, 0x0

    invoke-direct {v3, v4}, LSa/y;-><init>(I)V

    goto :goto_1

    :cond_1
    move-object/from16 v3, p2

    :goto_1
    and-int/lit8 v4, v0, 0x4

    if-eqz v4, :cond_2

    .line 3
    new-instance v4, LSa/B;

    const/4 v5, 0x0

    invoke-direct {v4, v5}, LSa/B;-><init>(I)V

    goto :goto_2

    :cond_2
    move-object/from16 v4, p3

    :goto_2
    and-int/lit8 v5, v0, 0x8

    if-eqz v5, :cond_3

    .line 4
    new-instance v5, LSa/C;

    const/4 v6, 0x0

    invoke-direct {v5, v6}, LSa/C;-><init>(I)V

    goto :goto_3

    :cond_3
    move-object/from16 v5, p4

    :goto_3
    and-int/lit8 v6, v0, 0x10

    if-eqz v6, :cond_4

    .line 5
    new-instance v6, LSa/D;

    const/4 v7, 0x0

    invoke-direct {v6, v7}, LSa/D;-><init>(I)V

    goto :goto_4

    :cond_4
    move-object/from16 v6, p5

    :goto_4
    and-int/lit8 v7, v0, 0x20

    if-eqz v7, :cond_5

    .line 6
    new-instance v7, LSa/E;

    const/4 v8, 0x0

    invoke-direct {v7, v8}, LSa/E;-><init>(I)V

    goto :goto_5

    :cond_5
    move-object/from16 v7, p6

    :goto_5
    and-int/lit8 v8, v0, 0x40

    if-eqz v8, :cond_6

    .line 7
    new-instance v8, LO/p0;

    const/4 v9, 0x1

    invoke-direct {v8, v9}, LO/p0;-><init>(I)V

    goto :goto_6

    :cond_6
    move-object/from16 v8, p7

    :goto_6
    and-int/lit16 v9, v0, 0x80

    if-eqz v9, :cond_7

    .line 8
    new-instance v9, LK/y0;

    const/4 v10, 0x1

    invoke-direct {v9, v10}, LK/y0;-><init>(I)V

    goto :goto_7

    :cond_7
    move-object/from16 v9, p8

    :goto_7
    and-int/lit16 v10, v0, 0x100

    if-eqz v10, :cond_8

    .line 9
    new-instance v10, LSa/F;

    const/4 v11, 0x0

    invoke-direct {v10, v11}, LSa/F;-><init>(I)V

    goto :goto_8

    :cond_8
    move-object/from16 v10, p9

    :goto_8
    and-int/lit16 v11, v0, 0x200

    if-eqz v11, :cond_9

    .line 10
    new-instance v11, LSa/G;

    const/4 v12, 0x0

    invoke-direct {v11, v12}, LSa/G;-><init>(I)V

    goto :goto_9

    :cond_9
    move-object/from16 v11, p10

    :goto_9
    and-int/lit16 v12, v0, 0x400

    if-eqz v12, :cond_a

    .line 11
    new-instance v12, LK/C0;

    const/4 v13, 0x1

    invoke-direct {v12, v13}, LK/C0;-><init>(I)V

    goto :goto_a

    :cond_a
    move-object/from16 v12, p11

    :goto_a
    and-int/lit16 v13, v0, 0x800

    if-eqz v13, :cond_b

    .line 12
    new-instance v13, LI/H0;

    const/4 v14, 0x2

    invoke-direct {v13, v14}, LI/H0;-><init>(I)V

    goto :goto_b

    :cond_b
    move-object/from16 v13, p12

    :goto_b
    and-int/lit16 v14, v0, 0x1000

    if-eqz v14, :cond_c

    .line 13
    new-instance v14, LI/I0;

    const/4 v15, 0x1

    invoke-direct {v14, v15}, LI/I0;-><init>(I)V

    goto :goto_c

    :cond_c
    move-object/from16 v14, p13

    :goto_c
    and-int/lit16 v15, v0, 0x2000

    if-eqz v15, :cond_d

    .line 14
    new-instance v15, LCc/a;

    move-object/from16 p1, v2

    const/4 v2, 0x4

    invoke-direct {v15, v2}, LCc/a;-><init>(I)V

    goto :goto_d

    :cond_d
    move-object/from16 p1, v2

    move-object/from16 v15, p14

    :goto_d
    and-int/lit16 v2, v0, 0x4000

    if-eqz v2, :cond_e

    .line 15
    new-instance v2, LF7/k;

    const/4 v0, 0x1

    invoke-direct {v2, v0}, LF7/k;-><init>(I)V

    goto :goto_e

    :cond_e
    move-object/from16 v2, p15

    :goto_e
    const v0, 0x8000

    and-int v0, p41, v0

    if-eqz v0, :cond_f

    .line 16
    new-instance v0, LI/J0;

    move-object/from16 p2, v2

    const/4 v2, 0x1

    invoke-direct {v0, v2}, LI/J0;-><init>(I)V

    goto :goto_f

    :cond_f
    move-object/from16 p2, v2

    move-object/from16 v0, p16

    :goto_f
    const/high16 v2, 0x10000

    and-int v2, p41, v2

    if-eqz v2, :cond_10

    .line 17
    new-instance v2, LO4/x;

    move-object/from16 p3, v0

    const/4 v0, 0x1

    invoke-direct {v2, v0}, LO4/x;-><init>(I)V

    goto :goto_10

    :cond_10
    move-object/from16 p3, v0

    move-object/from16 v2, p17

    :goto_10
    const/high16 v0, 0x20000

    and-int v0, p41, v0

    if-eqz v0, :cond_11

    .line 18
    new-instance v0, LK/V0;

    move-object/from16 p4, v2

    const/4 v2, 0x1

    invoke-direct {v0, v2}, LK/V0;-><init>(I)V

    goto :goto_11

    :cond_11
    move-object/from16 p4, v2

    move-object/from16 v0, p18

    :goto_11
    const/high16 v2, 0x40000

    and-int v2, p41, v2

    if-eqz v2, :cond_12

    .line 19
    new-instance v2, LRb/f;

    move-object/from16 p5, v0

    const/4 v0, 0x1

    invoke-direct {v2, v0}, LRb/f;-><init>(I)V

    goto :goto_12

    :cond_12
    move-object/from16 p5, v0

    move-object/from16 v2, p19

    :goto_12
    const/high16 v0, 0x80000

    and-int v0, p41, v0

    if-eqz v0, :cond_13

    .line 20
    new-instance v0, LRb/g;

    move-object/from16 p6, v2

    const/4 v2, 0x1

    invoke-direct {v0, v2}, LRb/g;-><init>(I)V

    goto :goto_13

    :cond_13
    move-object/from16 p6, v2

    move-object/from16 v0, p20

    :goto_13
    const/high16 v2, 0x100000

    and-int v2, p41, v2

    if-eqz v2, :cond_14

    .line 21
    new-instance v2, LRb/i;

    move-object/from16 p7, v0

    const/4 v0, 0x1

    invoke-direct {v2, v0}, LRb/i;-><init>(I)V

    goto :goto_14

    :cond_14
    move-object/from16 p7, v0

    move-object/from16 v2, p21

    :goto_14
    const/high16 v0, 0x200000

    and-int v0, p41, v0

    if-eqz v0, :cond_15

    .line 22
    new-instance v0, LSa/z;

    move-object/from16 p8, v2

    const/4 v2, 0x0

    invoke-direct {v0, v2}, LSa/z;-><init>(I)V

    goto :goto_15

    :cond_15
    move-object/from16 p8, v2

    move-object/from16 v0, p22

    :goto_15
    const/high16 v2, 0x400000

    and-int v2, p41, v2

    if-eqz v2, :cond_16

    .line 23
    new-instance v2, LRb/k;

    move-object/from16 p9, v0

    const/4 v0, 0x1

    invoke-direct {v2, v0}, LRb/k;-><init>(I)V

    goto :goto_16

    :cond_16
    move-object/from16 p9, v0

    move-object/from16 v2, p23

    :goto_16
    const/high16 v0, 0x800000

    and-int v0, p41, v0

    if-eqz v0, :cond_17

    .line 24
    new-instance v0, LRb/l;

    move-object/from16 p10, v2

    const/4 v2, 0x1

    invoke-direct {v0, v2}, LRb/l;-><init>(I)V

    goto :goto_17

    :cond_17
    move-object/from16 p10, v2

    move-object/from16 v0, p24

    :goto_17
    const/high16 v2, 0x1000000

    and-int v2, p41, v2

    if-eqz v2, :cond_18

    .line 25
    new-instance v2, LO/H;

    move-object/from16 p11, v0

    const/4 v0, 0x2

    invoke-direct {v2, v0}, LO/H;-><init>(I)V

    goto :goto_18

    :cond_18
    move-object/from16 p11, v0

    move-object/from16 v2, p25

    :goto_18
    const/high16 v0, 0x2000000

    and-int v0, p41, v0

    if-eqz v0, :cond_19

    .line 26
    new-instance v0, LCk/v0;

    move-object/from16 p12, v2

    const/4 v2, 0x3

    invoke-direct {v0, v2}, LCk/v0;-><init>(I)V

    goto :goto_19

    :cond_19
    move-object/from16 p12, v2

    move-object/from16 v0, p26

    :goto_19
    const/high16 v2, 0x4000000

    and-int v2, p41, v2

    if-eqz v2, :cond_1a

    .line 27
    new-instance v2, LRb/m;

    move-object/from16 p13, v0

    const/4 v0, 0x1

    invoke-direct {v2, v0}, LRb/m;-><init>(I)V

    goto :goto_1a

    :cond_1a
    move-object/from16 p13, v0

    move-object/from16 v2, p27

    :goto_1a
    const/high16 v0, 0x8000000

    and-int v0, p41, v0

    if-eqz v0, :cond_1b

    .line 28
    new-instance v0, LQa/b;

    move-object/from16 p14, v2

    const/4 v2, 0x2

    invoke-direct {v0, v2}, LQa/b;-><init>(I)V

    goto :goto_1b

    :cond_1b
    move-object/from16 p14, v2

    move-object/from16 v0, p28

    :goto_1b
    const/high16 v2, 0x10000000

    and-int v2, p41, v2

    if-eqz v2, :cond_1c

    .line 29
    new-instance v2, LFj/o;

    move-object/from16 p15, v0

    const/4 v0, 0x2

    invoke-direct {v2, v0}, LFj/o;-><init>(I)V

    goto :goto_1c

    :cond_1c
    move-object/from16 p15, v0

    move-object/from16 v2, p29

    :goto_1c
    const/high16 v0, 0x20000000

    and-int v0, p41, v0

    if-eqz v0, :cond_1d

    .line 30
    new-instance v0, LSa/A;

    move-object/from16 p16, v2

    const/4 v2, 0x0

    invoke-direct {v0, v2}, LSa/A;-><init>(I)V

    goto :goto_1d

    :cond_1d
    move-object/from16 p16, v2

    move-object/from16 v0, p30

    :goto_1d
    const/high16 v2, 0x40000000    # 2.0f

    and-int v2, p41, v2

    if-eqz v2, :cond_1e

    .line 31
    new-instance v2, LF7/a;

    move-object/from16 p17, v0

    const/4 v0, 0x1

    invoke-direct {v2, v0}, LF7/a;-><init>(I)V

    goto :goto_1e

    :cond_1e
    move-object/from16 p17, v0

    move-object/from16 v2, p31

    :goto_1e
    const/high16 v0, -0x80000000

    and-int v0, p41, v0

    if-eqz v0, :cond_1f

    .line 32
    sget-object v0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences$FlavorSelection;->DISABLED:Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences$FlavorSelection;

    goto :goto_1f

    :cond_1f
    move-object/from16 v0, p32

    :goto_1f
    and-int/lit8 v16, v1, 0x1

    const/16 v17, 0x0

    if-eqz v16, :cond_20

    move/from16 v16, v17

    goto :goto_20

    :cond_20
    move/from16 v16, p33

    :goto_20
    and-int/lit8 v18, v1, 0x2

    const/16 v19, 0x1

    if-eqz v18, :cond_21

    move/from16 v18, v19

    goto :goto_21

    :cond_21
    move/from16 v18, p34

    :goto_21
    and-int/lit8 v20, v1, 0x4

    if-eqz v20, :cond_22

    move/from16 v20, v17

    goto :goto_22

    :cond_22
    move/from16 v20, p35

    :goto_22
    and-int/lit8 v21, v1, 0x8

    if-eqz v21, :cond_23

    move/from16 v21, v17

    goto :goto_23

    :cond_23
    move/from16 v21, p36

    :goto_23
    and-int/lit8 v22, v1, 0x10

    if-eqz v22, :cond_24

    goto :goto_24

    :cond_24
    move/from16 v17, p37

    :goto_24
    and-int/lit8 v22, v1, 0x20

    if-eqz v22, :cond_25

    goto :goto_25

    :cond_25
    move/from16 v19, p38

    :goto_25
    and-int/lit8 v22, v1, 0x40

    .line 33
    const-string v23, ""

    if-eqz v22, :cond_26

    move-object/from16 v22, v23

    goto :goto_26

    :cond_26
    move-object/from16 v22, p39

    :goto_26
    and-int/lit16 v1, v1, 0x80

    if-eqz v1, :cond_27

    move-object/from16 p41, v23

    :goto_27
    move-object/from16 p18, p4

    move-object/from16 p19, p5

    move-object/from16 p20, p6

    move-object/from16 p21, p7

    move-object/from16 p22, p8

    move-object/from16 p23, p9

    move-object/from16 p24, p10

    move-object/from16 p25, p11

    move-object/from16 p26, p12

    move-object/from16 p27, p13

    move-object/from16 p28, p14

    move-object/from16 p29, p15

    move-object/from16 p30, p16

    move-object/from16 p31, p17

    move-object/from16 p33, v0

    move-object/from16 p32, v2

    move-object/from16 p4, v4

    move-object/from16 p5, v5

    move-object/from16 p6, v6

    move-object/from16 p7, v7

    move-object/from16 p8, v8

    move-object/from16 p9, v9

    move-object/from16 p10, v10

    move-object/from16 p11, v11

    move-object/from16 p12, v12

    move-object/from16 p13, v13

    move-object/from16 p14, v14

    move-object/from16 p15, v15

    move/from16 p34, v16

    move/from16 p38, v17

    move/from16 p35, v18

    move/from16 p39, v19

    move/from16 p36, v20

    move/from16 p37, v21

    move-object/from16 p40, v22

    move-object/from16 p16, p2

    move-object/from16 p17, p3

    move-object/from16 p3, v3

    move-object/from16 p2, p1

    move-object/from16 p1, p0

    goto :goto_28

    :cond_27
    move-object/from16 p41, p40

    goto :goto_27

    :goto_28
    invoke-virtual/range {p1 .. p41}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->getPreferenceItems(Loi/a;Loi/l;Loi/a;Loi/l;Loi/l;Loi/l;Loi/l;Loi/l;Loi/a;Loi/a;Loi/a;Loi/l;Loi/a;Loi/l;Loi/a;Loi/l;Loi/l;Loi/a;Loi/a;Loi/a;Loi/a;Loi/l;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/l;Loi/a;Loi/a;Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences$FlavorSelection;ZZZZZZLjava/lang/String;Ljava/lang/String;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method private static final getPreferenceItems$lambda$0()Lkotlin/Unit;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object v0
.end method

.method private static final getPreferenceItems$lambda$1(Z)Lkotlin/Unit;
    .locals 0

    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object p0
.end method

.method private static final getPreferenceItems$lambda$10()Lkotlin/Unit;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object v0
.end method

.method private static final getPreferenceItems$lambda$11(Z)Lkotlin/Unit;
    .locals 0

    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object p0
.end method

.method private static final getPreferenceItems$lambda$12()Lkotlin/Unit;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object v0
.end method

.method private static final getPreferenceItems$lambda$13(Z)Lkotlin/Unit;
    .locals 0

    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object p0
.end method

.method private static final getPreferenceItems$lambda$14()Lkotlin/Unit;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object v0
.end method

.method private static final getPreferenceItems$lambda$15(Z)Lkotlin/Unit;
    .locals 0

    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object p0
.end method

.method private static final getPreferenceItems$lambda$16(Z)Lkotlin/Unit;
    .locals 0

    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object p0
.end method

.method private static final getPreferenceItems$lambda$17()Lkotlin/Unit;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object v0
.end method

.method private static final getPreferenceItems$lambda$18()Lkotlin/Unit;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object v0
.end method

.method private static final getPreferenceItems$lambda$19()Lkotlin/Unit;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object v0
.end method

.method private static final getPreferenceItems$lambda$2()Lkotlin/Unit;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object v0
.end method

.method private static final getPreferenceItems$lambda$20()Lkotlin/Unit;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object v0
.end method

.method private static final getPreferenceItems$lambda$21(Z)Lkotlin/Unit;
    .locals 0

    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object p0
.end method

.method private static final getPreferenceItems$lambda$22()Lkotlin/Unit;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object v0
.end method

.method private static final getPreferenceItems$lambda$23()Lkotlin/Unit;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object v0
.end method

.method private static final getPreferenceItems$lambda$24()Lkotlin/Unit;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object v0
.end method

.method private static final getPreferenceItems$lambda$25()Lkotlin/Unit;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object v0
.end method

.method private static final getPreferenceItems$lambda$26()Lkotlin/Unit;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object v0
.end method

.method private static final getPreferenceItems$lambda$27()Lkotlin/Unit;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object v0
.end method

.method private static final getPreferenceItems$lambda$28(Z)Lkotlin/Unit;
    .locals 0

    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object p0
.end method

.method private static final getPreferenceItems$lambda$29()Lkotlin/Unit;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object v0
.end method

.method private static final getPreferenceItems$lambda$3(Z)Lkotlin/Unit;
    .locals 0

    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object p0
.end method

.method private static final getPreferenceItems$lambda$30()Lkotlin/Unit;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object v0
.end method

.method private static final getPreferenceItems$lambda$4(Z)Lkotlin/Unit;
    .locals 0

    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object p0
.end method

.method private static final getPreferenceItems$lambda$5(Z)Lkotlin/Unit;
    .locals 0

    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object p0
.end method

.method private static final getPreferenceItems$lambda$6(Z)Lkotlin/Unit;
    .locals 0

    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object p0
.end method

.method private static final getPreferenceItems$lambda$7(Z)Lkotlin/Unit;
    .locals 0

    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object p0
.end method

.method private static final getPreferenceItems$lambda$8()Lkotlin/Unit;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object v0
.end method

.method private static final getPreferenceItems$lambda$9()Lkotlin/Unit;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object v0
.end method

.method private final getShortcutsCategory(Loi/a;Loi/a;Loi/a;Loi/a;)Lcom/apple/android/music/settings2/model/b$a;
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)",
            "Lcom/apple/android/music/settings2/model/b$a;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v1, Lcom/apple/android/music/settings2/model/b$a;

    .line 4
    .line 5
    const v2, 0x7f1403e1

    .line 6
    .line 7
    .line 8
    const-string v3, "getString(...)"

    .line 9
    .line 10
    invoke-static {v0, v2, v3}, LJ3/C;->f(Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    new-instance v4, Lcom/apple/android/music/settings2/model/b$b$b;

    .line 15
    .line 16
    const v5, 0x7f140bec

    .line 17
    .line 18
    .line 19
    invoke-static {v0, v5, v3}, LJ3/C;->f(Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v5

    .line 23
    const/4 v8, 0x0

    .line 24
    const/4 v9, 0x0

    .line 25
    const/4 v6, 0x0

    .line 26
    const/4 v7, 0x0

    .line 27
    const/16 v11, 0x1fe

    .line 28
    .line 29
    move-object/from16 v10, p1

    .line 30
    .line 31
    invoke-direct/range {v4 .. v11}, Lcom/apple/android/music/settings2/model/b$b$b;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LSa/M;Loi/a;I)V

    .line 32
    .line 33
    .line 34
    new-instance v5, Lcom/apple/android/music/settings2/model/b$b$b;

    .line 35
    .line 36
    const v6, 0x7f1403ce

    .line 37
    .line 38
    .line 39
    invoke-static {v0, v6, v3}, LJ3/C;->f(Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v6

    .line 43
    const/4 v10, 0x0

    .line 44
    const/4 v7, 0x0

    .line 45
    const/4 v8, 0x0

    .line 46
    const/16 v12, 0x1fe

    .line 47
    .line 48
    move-object/from16 v11, p2

    .line 49
    .line 50
    invoke-direct/range {v5 .. v12}, Lcom/apple/android/music/settings2/model/b$b$b;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LSa/M;Loi/a;I)V

    .line 51
    .line 52
    .line 53
    const v6, 0x7f140127

    .line 54
    .line 55
    .line 56
    invoke-static {v0, v6, v3}, LJ3/C;->f(Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v9

    .line 60
    new-instance v8, LSa/N;

    .line 61
    .line 62
    sget-object v6, Lja/t0;->d:LO2/e$a;

    .line 63
    .line 64
    sget-object v7, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 65
    .line 66
    invoke-direct {v8, v6, v7}, LSa/N;-><init>(LO2/e$a;Ljava/lang/Boolean;)V

    .line 67
    .line 68
    .line 69
    new-instance v7, Lcom/apple/android/music/settings2/model/b$b$i;

    .line 70
    .line 71
    const/4 v10, 0x0

    .line 72
    const/4 v11, 0x0

    .line 73
    const/16 v12, 0x1c

    .line 74
    .line 75
    invoke-direct/range {v7 .. v12}, Lcom/apple/android/music/settings2/model/b$b$i;-><init>(LSa/N;Ljava/lang/String;Ljava/lang/String;Loi/l;I)V

    .line 76
    .line 77
    .line 78
    new-instance v8, Lcom/apple/android/music/settings2/model/b$b$b;

    .line 79
    .line 80
    const v6, 0x7f140406

    .line 81
    .line 82
    .line 83
    invoke-static {v0, v6, v3}, LJ3/C;->f(Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v9

    .line 87
    const/4 v12, 0x0

    .line 88
    const/4 v13, 0x0

    .line 89
    const/4 v11, 0x0

    .line 90
    const/16 v15, 0x1fe

    .line 91
    .line 92
    move-object/from16 v14, p3

    .line 93
    .line 94
    invoke-direct/range {v8 .. v15}, Lcom/apple/android/music/settings2/model/b$b$b;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LSa/M;Loi/a;I)V

    .line 95
    .line 96
    .line 97
    new-instance v9, Lcom/apple/android/music/settings2/model/b$b$b;

    .line 98
    .line 99
    const v6, 0x7f1403c1

    .line 100
    .line 101
    .line 102
    invoke-static {v0, v6, v3}, LJ3/C;->f(Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;ILjava/lang/String;)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v10

    .line 106
    const/4 v14, 0x0

    .line 107
    const/4 v11, 0x0

    .line 108
    const/4 v12, 0x0

    .line 109
    const/16 v16, 0x1fe

    .line 110
    .line 111
    move-object/from16 v15, p4

    .line 112
    .line 113
    invoke-direct/range {v9 .. v16}, Lcom/apple/android/music/settings2/model/b$b$b;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LSa/M;Loi/a;I)V

    .line 114
    .line 115
    .line 116
    const/4 v0, 0x5

    .line 117
    new-array v0, v0, [Lcom/apple/android/music/settings2/model/b$b;

    .line 118
    .line 119
    const/4 v3, 0x0

    .line 120
    aput-object v4, v0, v3

    .line 121
    .line 122
    const/4 v3, 0x1

    .line 123
    aput-object v5, v0, v3

    .line 124
    .line 125
    const/4 v3, 0x2

    .line 126
    aput-object v7, v0, v3

    .line 127
    .line 128
    const/4 v3, 0x3

    .line 129
    aput-object v8, v0, v3

    .line 130
    .line 131
    const/4 v3, 0x4

    .line 132
    aput-object v9, v0, v3

    .line 133
    .line 134
    invoke-static {v0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    const/16 v3, 0x3a

    .line 139
    .line 140
    const/4 v4, 0x0

    .line 141
    invoke-direct {v1, v2, v0, v4, v3}, Lcom/apple/android/music/settings2/model/b$a;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/CharSequence;I)V

    .line 142
    .line 143
    .line 144
    return-object v1
.end method

.method public static synthetic h(Z)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->getPreferenceItems$lambda$21(Z)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic i(Z)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->getPreferenceItems$lambda$7(Z)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic j(Z)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->getPreferenceItems$lambda$28(Z)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic k(Z)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->getPreferenceItems$lambda$3(Z)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic l(Z)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->getPreferenceItems$lambda$1(Z)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic m()Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->getPreferenceItems$lambda$10()Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic n()Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->getPreferenceItems$lambda$18()Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic o()Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->getPreferenceItems$lambda$22()Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic p()Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->getPreferenceItems$lambda$20()Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic q()Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->getPreferenceItems$lambda$19()Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic r()Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->getPreferenceItems$lambda$24()Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic s()Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->getPreferenceItems$lambda$2()Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic t()Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->getPreferenceItems$lambda$30()Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic u()Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->getPreferenceItems$lambda$9()Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic v(Z)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->getPreferenceItems$lambda$16(Z)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic w()Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->getPreferenceItems$lambda$8()Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic x()Lkotlin/Unit;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->getPreferenceItems$lambda$29()Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic y(Z)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->getPreferenceItems$lambda$13(Z)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic z(Z)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->getPreferenceItems$lambda$15(Z)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public final dismissSelectionDialog()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->_selectionDialog:LQj/j0;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-interface {p0, v0}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final dismissTextInputDialog()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->_textInputDialog:LQj/j0;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-interface {p0, v0}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final getPreferenceItems(Loi/a;Loi/l;Loi/a;Loi/l;Loi/l;Loi/l;Loi/l;Loi/l;Loi/a;Loi/a;Loi/a;Loi/l;Loi/a;Loi/l;Loi/a;Loi/l;Loi/l;Loi/a;Loi/a;Loi/a;Loi/a;Loi/l;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/l;Loi/a;Loi/a;Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences$FlavorSelection;ZZZZZZLjava/lang/String;Ljava/lang/String;)Ljava/util/List;
    .locals 18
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
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences$FlavorSelection;",
            "ZZZZZZ",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Lcom/apple/android/music/settings2/model/b;",
            ">;"
        }
    .end annotation

    move-object/from16 v13, p24

    move-object/from16 v14, p25

    move-object/from16 v15, p26

    move-object/from16 v0, p27

    move-object/from16 v1, p31

    const-string v2, "onChromecastAppIdClicked"

    move-object/from16 v3, p1

    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "onChromecastAllTypesToggled"

    move-object/from16 v4, p2

    invoke-static {v4, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "onAudioFlavorListClicked"

    move-object/from16 v7, p3

    invoke-static {v7, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "onRandomAudioFlavorToggled"

    move-object/from16 v6, p4

    invoke-static {v6, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "onBitStreamSwitchingToggled"

    move-object/from16 v8, p5

    invoke-static {v8, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "onHlsAlwaysToggled"

    move-object/from16 v9, p6

    invoke-static {v9, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "onDefaultBandwidthMeterToggled"

    move-object/from16 v10, p7

    invoke-static {v10, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "onExperimentalAdaptiveTrackToggled"

    move-object/from16 v11, p8

    invoke-static {v11, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "onKillMusicServiceClicked"

    move-object/from16 v12, p9

    invoke-static {v12, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "onInternalFeaturesClicked"

    move-object/from16 v5, p10

    invoke-static {v5, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "onDumpDbClicked"

    move-object/from16 v3, p11

    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "onPafFileToggled"

    move-object/from16 v3, p12

    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "onCaptureLogsClicked"

    move-object/from16 v3, p13

    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "onForceDataSaverToggled"

    move-object/from16 v3, p14

    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "onCrashAppleMusicClicked"

    move-object/from16 v3, p15

    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "onLibraryLoggerToggled"

    move-object/from16 v3, p16

    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "onLibraryAuditToggled"

    move-object/from16 v3, p17

    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "onDeveloperTokenClicked"

    move-object/from16 v3, p18

    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "onPrestoAppIdClicked"

    move-object/from16 v3, p19

    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "onIdmsEnvClicked"

    move-object/from16 v3, p20

    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "onAmsHeartbeatClicked"

    move-object/from16 v3, p21

    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "onCpuLoggingWhenBackgroundedToggled"

    move-object/from16 v3, p22

    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "onMockNearbyLocationClicked"

    move-object/from16 v3, p23

    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "onWhatsNewClicked"

    invoke-static {v13, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "onInappBannerClicked"

    invoke-static {v14, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "onSonosUiClicked"

    invoke-static {v15, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "onConsumptionUiClicked"

    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "onJingleIpClicked"

    move-object/from16 v13, p28

    invoke-static {v13, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "onLeakCanaryToggled"

    move-object/from16 v13, p29

    invoke-static {v13, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "onGuidClicked"

    move-object/from16 v13, p30

    invoke-static {v13, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "onApnsEnvironmentClicked"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "flavorSelection"

    move-object/from16 v0, p32

    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "guid"

    move-object/from16 v13, p39

    invoke-static {v13, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "applicationUid"

    move-object/from16 v13, p40

    invoke-static {v13, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 2
    invoke-direct/range {p0 .. p2}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->getChromecastCategory(Loi/a;Loi/l;)Lcom/apple/android/music/settings2/model/b$a;

    move-result-object v4

    .line 3
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move/from16 v3, p35

    move/from16 v4, p36

    move/from16 v5, p37

    move-object v1, v0

    move-object v13, v2

    move-object/from16 v0, p0

    move/from16 v2, p34

    .line 4
    invoke-direct/range {v0 .. v12}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->getPlaybackCategory(Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences$FlavorSelection;ZZZZLoi/l;Loi/a;Loi/l;Loi/l;Loi/l;Loi/l;Loi/a;)Lcom/apple/android/music/settings2/model/b$a;

    move-result-object v1

    .line 5
    invoke-virtual {v13, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object/from16 v1, p0

    move-object/from16 v4, p10

    move-object/from16 v5, p11

    move-object/from16 v6, p12

    move-object/from16 v7, p13

    move-object/from16 v8, p14

    move-object/from16 v9, p15

    move-object/from16 v10, p16

    move-object/from16 v11, p17

    move-object/from16 v12, p18

    move-object/from16 v14, p20

    move-object/from16 v15, p21

    move-object/from16 v16, p22

    move-object/from16 v17, p23

    move/from16 v3, p33

    move/from16 v2, p38

    move-object v0, v13

    move-object/from16 v13, p19

    .line 6
    invoke-direct/range {v1 .. v17}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->getForceValuesCategory(ZZLoi/a;Loi/a;Loi/l;Loi/a;Loi/l;Loi/a;Loi/l;Loi/l;Loi/a;Loi/a;Loi/a;Loi/a;Loi/l;Loi/a;)Lcom/apple/android/music/settings2/model/b$a;

    move-result-object v2

    .line 7
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object/from16 v13, p24

    move-object/from16 v14, p25

    move-object/from16 v15, p26

    move-object/from16 v2, p27

    .line 8
    invoke-direct {v1, v13, v14, v15, v2}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->getShortcutsCategory(Loi/a;Loi/a;Loi/a;Loi/a;)Lcom/apple/android/music/settings2/model/b$a;

    move-result-object v2

    .line 9
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object/from16 v2, p31

    .line 10
    invoke-direct {v1, v2}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->getApnsCategory(Loi/a;)Lcom/apple/android/music/settings2/model/b$a;

    move-result-object v2

    .line 11
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object/from16 p4, p28

    move-object/from16 p5, p29

    move-object/from16 p6, p30

    move-object/from16 p2, p39

    move-object/from16 p3, p40

    move-object/from16 p1, v1

    .line 12
    invoke-direct/range {p1 .. p6}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->getMiscellaneousCategory(Ljava/lang/String;Ljava/lang/String;Loi/a;Loi/l;Loi/a;)Lcom/apple/android/music/settings2/model/b$a;

    move-result-object v1

    .line 13
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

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
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->preferencesStateFlow:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSelectionDialog()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "LSa/x;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->selectionDialog:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSettingsManager()Lja/E0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->settingsManager:Lja/E0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getTextInputDialog()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "LSa/I;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->textInputDialog:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final showSelectionDialog(LSa/w;Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "selection"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "selected"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->_selectionDialog:LQj/j0;

    .line 12
    .line 13
    new-instance v0, LSa/x;

    .line 14
    .line 15
    invoke-direct {v0, p1, p2}, LSa/x;-><init>(LSa/w;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {p0, v0}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final showTextInputDialog(LSa/H;Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "textInput"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "initialValue"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->_textInputDialog:LQj/j0;

    .line 12
    .line 13
    new-instance v0, LSa/I;

    .line 14
    .line 15
    invoke-direct {v0, p1, p2}, LSa/I;-><init>(LSa/H;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {p0, v0}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
