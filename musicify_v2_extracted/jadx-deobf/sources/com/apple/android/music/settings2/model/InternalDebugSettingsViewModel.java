package com.apple.android.music.settings2.model;

import ai.C8541r;
import android.app.Application;
import android.content.Context;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.C9161c0;
import bi.C10076o;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.google.android.exoplayer2.util.MimeTypes;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p195J3.C2448C;
import p195J3.C2495e;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p296O2.AbstractC4310e;
import p355Qj.C4901y0;
import p355Qj.C4903z0;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p355Qj.InterfaceC4871j0;
import p355Qj.InterfaceC4899x0;
import p388Sa.C5772I;
import p388Sa.C5777N;
import p388Sa.C5819x;
import p388Sa.EnumC5771H;
import p388Sa.EnumC5818w;
import p712ja.C19367B;
import p712ja.C19374E0;
import p712ja.C19383J;
import p712ja.C19390M0;
import p712ja.C19412Y;
import p712ja.C19422c;
import p712ja.C19463t0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 k2\u00020\u0001:\u0001lB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\u000eJ¥\u0005\u0010C\u001a\b\u0012\u0004\u0012\u00020B0A2\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u0014\b\u0002\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u0014\b\u0002\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u0014\b\u0002\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u0014\b\u0002\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u0014\b\u0002\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u0014\b\u0002\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u000e\b\u0002\u0010!\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u000e\b\u0002\u0010\"\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u0014\b\u0002\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u000e\b\u0002\u0010$\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u0014\b\u0002\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u000e\b\u0002\u0010&\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u0014\b\u0002\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u0014\b\u0002\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u000e\b\u0002\u0010)\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u000e\b\u0002\u0010*\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u000e\b\u0002\u0010+\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u000e\b\u0002\u0010,\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u0014\b\u0002\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u000e\b\u0002\u0010.\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u000e\b\u0002\u0010/\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u000e\b\u0002\u00100\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u000e\b\u0002\u00101\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u000e\b\u0002\u00102\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u000e\b\u0002\u00103\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u0014\b\u0002\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u000e\b\u0002\u00105\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u000e\b\u0002\u00106\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\b\b\u0002\u00108\u001a\u0002072\b\b\u0002\u00109\u001a\u00020\u00182\b\b\u0002\u0010:\u001a\u00020\u00182\b\b\u0002\u0010;\u001a\u00020\u00182\b\b\u0002\u0010<\u001a\u00020\u00182\b\b\u0002\u0010=\u001a\u00020\u00182\b\b\u0002\u0010>\u001a\u00020\u00182\b\b\u0002\u0010?\u001a\u00020\b2\b\b\u0002\u0010@\u001a\u00020\b¢\u0006\u0004\bC\u0010DJ\u001d\u0010F\u001a\u00020E2\f\u00106\u001a\b\u0012\u0004\u0012\u00020\n0\u0015H\u0002¢\u0006\u0004\bF\u0010GJ1\u0010H\u001a\u00020E2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u0017H\u0002¢\u0006\u0004\bH\u0010IJ·\u0001\u0010J\u001a\u00020E2\u0006\u00108\u001a\u0002072\u0006\u0010:\u001a\u00020\u00182\u0006\u0010;\u001a\u00020\u00182\u0006\u0010<\u001a\u00020\u00182\u0006\u0010=\u001a\u00020\u00182\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\n0\u0015H\u0002¢\u0006\u0004\bJ\u0010KJ\u0081\u0002\u0010L\u001a\u00020E2\u0006\u0010>\u001a\u00020\u00182\u0006\u00109\u001a\u00020\u00182\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\n0\u0015H\u0002¢\u0006\u0004\bL\u0010MJG\u0010N\u001a\u00020E2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\f\u00100\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\f\u00101\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\f\u00102\u001a\b\u0012\u0004\u0012\u00020\n0\u0015H\u0002¢\u0006\u0004\bN\u0010OJO\u0010P\u001a\u00020E2\u0006\u0010?\u001a\u00020\b2\u0006\u0010@\u001a\u00020\b2\f\u00103\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\f\u00105\u001a\b\u0012\u0004\u0012\u00020\n0\u0015H\u0002¢\u0006\u0004\bP\u0010QR\u0014\u0010S\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0017\u0010V\u001a\u00020U8\u0006¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010YR\u001c\u0010\\\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010[0Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R\u001f\u0010_\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010[0^8\u0006¢\u0006\f\n\u0004\b_\u0010`\u001a\u0004\ba\u0010bR\u001c\u0010d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010c0Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010]R\u001f\u0010e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010c0^8\u0006¢\u0006\f\n\u0004\be\u0010`\u001a\u0004\bf\u0010bR\u001c\u0010h\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010g0Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010]R\u001f\u0010i\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010g0^8\u0006¢\u0006\f\n\u0004\bi\u0010`\u001a\u0004\bj\u0010b¨\u0006m"}, m26487d2 = {"Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "LSa/w;", "selection", "", "selected", "", "showSelectionDialog", "(LSa/w;Ljava/lang/String;)V", "dismissSelectionDialog", "()V", "LSa/H;", "textInput", "initialValue", "showTextInputDialog", "(LSa/H;Ljava/lang/String;)V", "dismissTextInputDialog", "Lkotlin/Function0;", "onChromecastAppIdClicked", "Lkotlin/Function1;", "", "onChromecastAllTypesToggled", "onAudioFlavorListClicked", "onRandomAudioFlavorToggled", "onBitStreamSwitchingToggled", "onHlsAlwaysToggled", "onDefaultBandwidthMeterToggled", "onExperimentalAdaptiveTrackToggled", "onKillMusicServiceClicked", "onInternalFeaturesClicked", "onDumpDbClicked", "onPafFileToggled", "onCaptureLogsClicked", "onForceDataSaverToggled", "onCrashAppleMusicClicked", "onLibraryLoggerToggled", "onLibraryAuditToggled", "onDeveloperTokenClicked", "onPrestoAppIdClicked", "onIdmsEnvClicked", "onAmsHeartbeatClicked", "onCpuLoggingWhenBackgroundedToggled", "onMockNearbyLocationClicked", "onWhatsNewClicked", "onInappBannerClicked", "onSonosUiClicked", "onConsumptionUiClicked", "onJingleIpClicked", "onLeakCanaryToggled", "onGuidClicked", "onApnsEnvironmentClicked", "Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences$FlavorSelection;", "flavorSelection", "isDumpDbInProgress", "bitStreamSwitchingEnabled", "hlsAlwaysEnabled", "useDefaultBandwidthMeter", "experimentalAdaptiveTrackEnabled", "pafFileEnabled", "guid", "applicationUid", "", "Lcom/apple/android/music/settings2/model/b;", "getPreferenceItems", "(Loi/a;Loi/l;Loi/a;Loi/l;Loi/l;Loi/l;Loi/l;Loi/l;Loi/a;Loi/a;Loi/a;Loi/l;Loi/a;Loi/l;Loi/a;Loi/l;Loi/l;Loi/a;Loi/a;Loi/a;Loi/a;Loi/l;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/l;Loi/a;Loi/a;Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences$FlavorSelection;ZZZZZZLjava/lang/String;Ljava/lang/String;)Ljava/util/List;", "Lcom/apple/android/music/settings2/model/b$a;", "getApnsCategory", "(Loi/a;)Lcom/apple/android/music/settings2/model/b$a;", "getChromecastCategory", "(Loi/a;Loi/l;)Lcom/apple/android/music/settings2/model/b$a;", "getPlaybackCategory", "(Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences$FlavorSelection;ZZZZLoi/l;Loi/a;Loi/l;Loi/l;Loi/l;Loi/l;Loi/a;)Lcom/apple/android/music/settings2/model/b$a;", "getForceValuesCategory", "(ZZLoi/a;Loi/a;Loi/l;Loi/a;Loi/l;Loi/a;Loi/l;Loi/l;Loi/a;Loi/a;Loi/a;Loi/a;Loi/l;Loi/a;)Lcom/apple/android/music/settings2/model/b$a;", "getShortcutsCategory", "(Loi/a;Loi/a;Loi/a;Loi/a;)Lcom/apple/android/music/settings2/model/b$a;", "getMiscellaneousCategory", "(Ljava/lang/String;Ljava/lang/String;Loi/a;Loi/l;Loi/a;)Lcom/apple/android/music/settings2/model/b$a;", "Lcom/apple/android/music/AppleMusicApplication;", "appleMusicApplication", "Lcom/apple/android/music/AppleMusicApplication;", "Lja/E0;", "settingsManager", "Lja/E0;", "getSettingsManager", "()Lja/E0;", "LQj/j0;", "LO2/e;", "_preferencesStateFlow", "LQj/j0;", "LQj/x0;", "preferencesStateFlow", "LQj/x0;", "getPreferencesStateFlow", "()LQj/x0;", "LSa/x;", "_selectionDialog", "selectionDialog", "getSelectionDialog", "LSa/I;", "_textInputDialog", "textInputDialog", "getTextInputDialog", "Companion", "b", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class InternalDebugSettingsViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final String TAG = "InternalDebugSettingsViewModel";
    private final InterfaceC4871j0<AbstractC4310e> _preferencesStateFlow;
    private final InterfaceC4871j0<C5819x> _selectionDialog;
    private final InterfaceC4871j0<C5772I> _textInputDialog;
    private final AppleMusicApplication appleMusicApplication;
    private final InterfaceC4899x0<AbstractC4310e> preferencesStateFlow;
    private final InterfaceC4899x0<C5819x> selectionDialog;
    private final C19374E0 settingsManager;
    private final InterfaceC4899x0<C5772I> textInputDialog;

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.InternalDebugSettingsViewModel$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.InternalDebugSettingsViewModel$1", m24904f = "InternalDebugSettingsViewModel.kt", m24905l = {71}, m24906m = "invokeSuspend")
    public static final class C15045a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51153a;

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.InternalDebugSettingsViewModel$a$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InternalDebugSettingsViewModel f51155a;

            public a(InternalDebugSettingsViewModel internalDebugSettingsViewModel) {
                this.f51155a = internalDebugSettingsViewModel;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                Object objEmit = this.f51155a._preferencesStateFlow.emit((AbstractC4310e) obj, continuation);
                return objEmit == EnumC18475a.COROUTINE_SUSPENDED ? objEmit : Unit.f64582a;
            }
        }

        public C15045a(Continuation<? super C15045a> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return InternalDebugSettingsViewModel.this.new C15045a(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15045a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51153a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InternalDebugSettingsViewModel internalDebugSettingsViewModel = InternalDebugSettingsViewModel.this;
                InterfaceC4864g<AbstractC4310e> data = internalDebugSettingsViewModel.getSettingsManager().f61991a.getData();
                a aVar = new a(internalDebugSettingsViewModel);
                this.f51153a = 1;
                if (data.collect(aVar, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InternalDebugSettingsViewModel(Application application) {
        super(application);
        C19981l.m26525g(application, "application");
        AppleMusicApplication appleMusicApplication = (AppleMusicApplication) application;
        this.appleMusicApplication = appleMusicApplication;
        this.settingsManager = appleMusicApplication.m15187e();
        C4901y0 c4901y0M7132a = C4903z0.m7132a(null);
        this._preferencesStateFlow = c4901y0M7132a;
        this.preferencesStateFlow = C12947Q0.m16676f(c4901y0M7132a);
        C4901y0 c4901y0M7132a2 = C4903z0.m7132a(null);
        this._selectionDialog = c4901y0M7132a2;
        this.selectionDialog = C12947Q0.m16676f(c4901y0M7132a2);
        C4901y0 c4901y0M7132a3 = C4903z0.m7132a(null);
        this._textInputDialog = c4901y0M7132a3;
        this.textInputDialog = C12947Q0.m16676f(c4901y0M7132a3);
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C15045a(null), 3);
    }

    private final AbstractC15100b.a getApnsCategory(InterfaceC21222a<Unit> onApnsEnvironmentClicked) {
        return new AbstractC15100b.a(C2448C.m3857f(this, R.string.debug_settings_category_apns, "getString(...)"), C10076o.m14390t(new AbstractC15100b.b.C26191b(C2448C.m3857f(this, R.string.debug_apns_environment, "getString(...)"), getApplication().getApplicationContext().getString(R.string.debug_apns_environment_sum), false, null, null, onApnsEnvironmentClicked, C13449BR.sharedPlaylist), new AbstractC15100b.b.i(new C5777N(C19367B.f61953h, Boolean.TRUE), C2448C.m3857f(this, R.string.debug_enable_apns_channel_subscriptions, "getString(...)"), getApplication().getApplicationContext().getString(R.string.debug_enable_apns_channel_subscriptions_sum), null, 24)), null, 58);
    }

    private final AbstractC15100b.a getChromecastCategory(InterfaceC21222a<Unit> onChromecastAppIdClicked, InterfaceC21233l<? super Boolean, Unit> onChromecastAllTypesToggled) {
        String strM3857f = C2448C.m3857f(this, R.string.debug_settings_category_chromecast, "getString(...)");
        AbstractC15100b.b.C26191b c26191b = new AbstractC15100b.b.C26191b(C2448C.m3857f(this, R.string.debug_chromecast, "getString(...)"), null, false, null, null, onChromecastAppIdClicked, 382);
        String strM3857f2 = C2448C.m3857f(this, R.string.debug_enable_chromecast_qa, "getString(...)");
        String string = getApplication().getApplicationContext().getString(R.string.debug_enable_chromecast_qa_description);
        AbstractC4310e.a<Boolean> aVar = C19367B.f61948c;
        Boolean bool = Boolean.FALSE;
        return new AbstractC15100b.a(strM3857f, C10076o.m14390t(c26191b, new AbstractC15100b.b.i(new C5777N(aVar, bool), strM3857f2, string, null, 24), new AbstractC15100b.b.i(new C5777N(C19367B.f61947b, bool), C2448C.m3857f(this, R.string.debug_enable_chromecast_extra_media, "getString(...)"), getApplication().getApplicationContext().getString(R.string.debug_enable_chromecast_extra_media_sum), onChromecastAllTypesToggled, 8)), null, 58);
    }

    private final AbstractC15100b.a getForceValuesCategory(boolean pafFileEnabled, boolean isDumpDbInProgress, InterfaceC21222a<Unit> onInternalFeaturesClicked, InterfaceC21222a<Unit> onDumpDbClicked, InterfaceC21233l<? super Boolean, Unit> onPafFileToggled, InterfaceC21222a<Unit> onCaptureLogsClicked, InterfaceC21233l<? super Boolean, Unit> onForceDataSaverToggled, InterfaceC21222a<Unit> onCrashAppleMusicClicked, InterfaceC21233l<? super Boolean, Unit> onLibraryLoggerToggled, InterfaceC21233l<? super Boolean, Unit> onLibraryAuditToggled, InterfaceC21222a<Unit> onDeveloperTokenClicked, InterfaceC21222a<Unit> onPrestoAppIdClicked, InterfaceC21222a<Unit> onIdmsEnvClicked, InterfaceC21222a<Unit> onAmsHeartbeatClicked, InterfaceC21233l<? super Boolean, Unit> onCpuLoggingWhenBackgroundedToggled, InterfaceC21222a<Unit> onMockNearbyLocationClicked) {
        String strM3857f = C2448C.m3857f(this, R.string.debug_settings_category_force_values_and_actions, "getString(...)");
        AbstractC15100b.b.C26191b c26191b = new AbstractC15100b.b.C26191b(C2448C.m3857f(this, R.string.debug_settings_internal_features, "getString(...)"), null, false, null, null, onInternalFeaturesClicked, 382);
        AbstractC15100b.b.C26191b c26191b2 = new AbstractC15100b.b.C26191b(C2448C.m3857f(this, R.string.copy_db_text, "getString(...)"), isDumpDbInProgress ? getApplication().getApplicationContext().getString(R.string.copy_db_saving) : null, false, null, null, onDumpDbClicked, 506);
        AbstractC15100b.b.e eVar = new AbstractC15100b.b.e(pafFileEnabled, C2448C.m3857f(this, R.string.debug_settings_paf_file, "getString(...)"), null, false, onPafFileToggled, 12);
        AbstractC15100b.b.C26191b c26191b3 = new AbstractC15100b.b.C26191b(C2448C.m3857f(this, R.string.debug_capture_logs, "getString(...)"), getApplication().getApplicationContext().getString(R.string.debug_capture_logs_summary), false, null, null, onCaptureLogsClicked, 506);
        String strM3857f2 = C2448C.m3857f(this, R.string.debug_settings_force_performance_metrics, "getString(...)");
        C19422c.f62311a.getClass();
        AbstractC4310e.a<Boolean> aVar = C19422c.f62298N;
        Boolean bool = Boolean.FALSE;
        AbstractC15100b.b.i iVar = new AbstractC15100b.b.i(new C5777N(aVar, bool), strM3857f2, null, null, 28);
        AbstractC15100b.b.i iVar2 = new AbstractC15100b.b.i(new C5777N(C19367B.f61955j, bool), C2448C.m3857f(this, R.string.debug_settings_save_page_render_perf_metrics, "getString(...)"), null, null, 28);
        AbstractC15100b.b.i iVar3 = new AbstractC15100b.b.i(new C5777N(C19367B.f61959n, bool), C2448C.m3857f(this, R.string.debug_settings_force_data_saver_enabled, "getString(...)"), null, onForceDataSaverToggled, 12);
        AbstractC15100b.b.C26191b c26191b4 = new AbstractC15100b.b.C26191b(C2448C.m3857f(this, R.string.debug_settings_crash_apple_music, "getString(...)"), getApplication().getApplicationContext().getString(R.string.debug_settings_crash_apple_music_summary), false, null, null, onCrashAppleMusicClicked, 506);
        String strM3857f3 = C2448C.m3857f(this, R.string.debug_settings_library_logger, "getString(...)");
        C19412Y.f62180a.getClass();
        AbstractC15100b.b.i iVar4 = new AbstractC15100b.b.i(new C5777N(C19412Y.f62184e, Boolean.TRUE), strM3857f3, null, onLibraryLoggerToggled, 12);
        AbstractC15100b.b.i iVar5 = new AbstractC15100b.b.i(new C5777N(C19367B.f61961p, bool), C2448C.m3857f(this, R.string.debug_settings_libraryaudit_run, "getString(...)"), null, onLibraryAuditToggled, 12);
        AbstractC15100b.b.C26191b c26191b5 = new AbstractC15100b.b.C26191b(C2448C.m3857f(this, R.string.debug_settings_developer_token, "getString(...)"), null, false, null, null, onDeveloperTokenClicked, 510);
        String strM3857f4 = C2448C.m3857f(this, R.string.debug_settings_search_weights, "getString(...)");
        C19390M0.f62101a.getClass();
        AbstractC15100b.b.i iVar6 = new AbstractC15100b.b.i(new C5777N(C19390M0.f62102b, bool), strM3857f4, null, null, 28);
        AbstractC15100b.b.i iVar7 = new AbstractC15100b.b.i(new C5777N(C19367B.f61969x, bool), C2448C.m3857f(this, R.string.debug_always_show_tooltips, "getString(...)"), null, null, 28);
        AbstractC15100b.b.C26191b c26191b6 = new AbstractC15100b.b.C26191b(C2448C.m3857f(this, R.string.debug_presto_package_name, "getString(...)"), null, false, null, null, onPrestoAppIdClicked, 382);
        AbstractC15100b.b.C26191b c26191b7 = new AbstractC15100b.b.C26191b(C2448C.m3857f(this, R.string.debug_idms_env, "getString(...)"), null, false, null, null, onIdmsEnvClicked, 382);
        AbstractC15100b.b.C26191b c26191b8 = new AbstractC15100b.b.C26191b(C2448C.m3857f(this, R.string.debug_perform_ams_heartbeat, "getString(...)"), null, false, null, null, onAmsHeartbeatClicked, 510);
        AbstractC15100b.b.i iVar8 = new AbstractC15100b.b.i(new C5777N(C19367B.f61950e, bool), C2448C.m3857f(this, R.string.debug_settings_cpu_logging_when_backgrounded, "getString(...)"), null, onCpuLoggingWhenBackgroundedToggled, 12);
        AbstractC15100b.b.i iVar9 = new AbstractC15100b.b.i(new C5777N(C19367B.f61963r, bool), C2448C.m3857f(this, R.string.debug_settings_enable_memory_usage_overlay, "getString(...)"), null, null, 28);
        String string = getApplication().getApplicationContext().getString(R.string.debug_settings_mock_last_nearby_location);
        C19981l.m26524f(string, "getString(...)");
        return new AbstractC15100b.a(strM3857f, C10076o.m14390t(c26191b, c26191b2, eVar, c26191b3, iVar, iVar2, iVar3, c26191b4, iVar4, iVar5, c26191b5, iVar6, iVar7, c26191b6, c26191b7, c26191b8, iVar8, iVar9, new AbstractC15100b.b.C26191b(string, getApplication().getApplicationContext().getString(R.string.debug_settings_mock_last_nearby_location_summary), false, null, null, onMockNearbyLocationClicked, 506)), null, 58);
    }

    private final AbstractC15100b.a getMiscellaneousCategory(String guid, String applicationUid, InterfaceC21222a<Unit> onJingleIpClicked, InterfaceC21233l<? super Boolean, Unit> onLeakCanaryToggled, InterfaceC21222a<Unit> onGuidClicked) {
        String string = applicationUid.length() == 0 ? getApplication().getApplicationContext().getString(R.string.debug_settings_application_uid) : C2495e.m3980a(getApplication().getApplicationContext().getString(R.string.debug_settings_application_uid), ": ", applicationUid);
        C19981l.m26522d(string);
        String strM3857f = C2448C.m3857f(this, R.string.debug_settings_category_miscellaneous, "getString(...)");
        AbstractC15100b.b.C26191b c26191b = new AbstractC15100b.b.C26191b(C2448C.m3857f(this, R.string.debug_settings_jingle_ip, "getString(...)"), null, false, null, null, onJingleIpClicked, 382);
        AbstractC15100b.b.C26191b c26191b2 = new AbstractC15100b.b.C26191b(string, null, false, null, null, null, 1014);
        String strM3857f2 = C2448C.m3857f(this, R.string.title_preference_leakcanary, "getString(...)");
        AbstractC4310e.a<Boolean> aVar = C19367B.f61971z;
        Boolean bool = Boolean.FALSE;
        return new AbstractC15100b.a(strM3857f, C10076o.m14390t(c26191b, c26191b2, new AbstractC15100b.b.i(new C5777N(aVar, bool), strM3857f2, null, onLeakCanaryToggled, 12), new AbstractC15100b.b.i(new C5777N(C19367B.f61944A, bool), C2448C.m3857f(this, R.string.title_preference_compose_page_banner, "getString(...)"), getApplication().getApplicationContext().getString(R.string.debug_settings_compose_page_banner_summary), null, 24), new AbstractC15100b.b.C26191b(C2448C.m3857f(this, R.string.debug_settings_device_guid, "getString(...)"), guid, false, null, null, onGuidClicked, 506)), null, 58);
    }

    private final AbstractC15100b.a getPlaybackCategory(MediaPlaybackPreferences.FlavorSelection flavorSelection, boolean bitStreamSwitchingEnabled, boolean hlsAlwaysEnabled, boolean useDefaultBandwidthMeter, boolean experimentalAdaptiveTrackEnabled, InterfaceC21233l<? super Boolean, Unit> onRandomAudioFlavorToggled, InterfaceC21222a<Unit> onAudioFlavorListClicked, InterfaceC21233l<? super Boolean, Unit> onBitStreamSwitchingToggled, InterfaceC21233l<? super Boolean, Unit> onHlsAlwaysToggled, InterfaceC21233l<? super Boolean, Unit> onDefaultBandwidthMeterToggled, InterfaceC21233l<? super Boolean, Unit> onExperimentalAdaptiveTrackToggled, InterfaceC21222a<Unit> onKillMusicServiceClicked) {
        String string;
        boolean z10 = flavorSelection.ordinal() > 0;
        if (z10) {
            String[] stringArray = getApplication().getApplicationContext().getResources().getStringArray(R.array.asset_flavor_selection_entries);
            C19981l.m26524f(stringArray, "getStringArray(...)");
            Context applicationContext = getApplication().getApplicationContext();
            int iOrdinal = flavorSelection.ordinal() - 1;
            string = applicationContext.getString(R.string.debug_settings_asset_flavor_selection_current, (iOrdinal < 0 || iOrdinal >= stringArray.length) ? flavorSelection.name() : stringArray[iOrdinal]);
        } else {
            string = getApplication().getApplicationContext().getString(R.string.debug_settings_asset_flavor_selection_enable);
        }
        C19981l.m26522d(string);
        String strM3857f = C2448C.m3857f(this, R.string.debug_settings_category_playback, "getString(...)");
        AbstractC15100b.b.e eVar = new AbstractC15100b.b.e(z10, C2448C.m3857f(this, R.string.debug_settings_random_audio_flavor, "getString(...)"), null, false, onRandomAudioFlavorToggled, 12);
        AbstractC15100b.b.C26191b c26191b = new AbstractC15100b.b.C26191b(C2448C.m3857f(this, R.string.debug_settings_asset_flavor_selection, "getString(...)"), string, z10, null, null, onAudioFlavorListClicked, C13449BR.secondarySubTitle);
        AbstractC15100b.b.e eVar2 = new AbstractC15100b.b.e(bitStreamSwitchingEnabled, C2448C.m3857f(this, R.string.debug_settings_bit_stream_switching, "getString(...)"), null, false, onBitStreamSwitchingToggled, 12);
        AbstractC15100b.b.e eVar3 = new AbstractC15100b.b.e(hlsAlwaysEnabled, C2448C.m3857f(this, R.string.debug_enable_hls_stream_always, "getString(...)"), null, false, onHlsAlwaysToggled, 12);
        AbstractC15100b.b.e eVar4 = new AbstractC15100b.b.e(useDefaultBandwidthMeter, C2448C.m3857f(this, R.string.debug_settings_use_default_bandwith_meter, "getString(...)"), null, false, onDefaultBandwidthMeterToggled, 12);
        AbstractC15100b.b.e eVar5 = new AbstractC15100b.b.e(experimentalAdaptiveTrackEnabled, C2448C.m3857f(this, R.string.debug_settings_experimental_adaptive_track_selection, "getString(...)"), null, false, onExperimentalAdaptiveTrackToggled, 12);
        String strM3857f2 = C2448C.m3857f(this, R.string.debug_settings_extra_logs_downloads, "getString(...)");
        C19383J.f62054a.getClass();
        return new AbstractC15100b.a(strM3857f, C10076o.m14390t(eVar, c26191b, eVar2, eVar3, eVar4, eVar5, new AbstractC15100b.b.i(new C5777N(C19383J.f62060g, Boolean.TRUE), strM3857f2, null, null, 28), new AbstractC15100b.b.C26191b(C2448C.m3857f(this, R.string.debug_setting_kill_music_service, "getString(...)"), null, false, null, null, onKillMusicServiceClicked, 510)), null, 58);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$1(boolean z10) {
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$11(boolean z10) {
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$13(boolean z10) {
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$15(boolean z10) {
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$16(boolean z10) {
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$21(boolean z10) {
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$28(boolean z10) {
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$3(boolean z10) {
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$4(boolean z10) {
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$5(boolean z10) {
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$6(boolean z10) {
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$7(boolean z10) {
        return Unit.f64582a;
    }

    private final AbstractC15100b.a getShortcutsCategory(InterfaceC21222a<Unit> onWhatsNewClicked, InterfaceC21222a<Unit> onInappBannerClicked, InterfaceC21222a<Unit> onSonosUiClicked, InterfaceC21222a<Unit> onConsumptionUiClicked) {
        return new AbstractC15100b.a(C2448C.m3857f(this, R.string.debug_settings_category_shortcuts, "getString(...)"), C10076o.m14390t(new AbstractC15100b.b.C26191b(C2448C.m3857f(this, R.string.whats_new_debug, "getString(...)"), null, false, null, null, onWhatsNewClicked, 510), new AbstractC15100b.b.C26191b(C2448C.m3857f(this, R.string.debug_inapp_banner, "getString(...)"), null, false, null, null, onInappBannerClicked, 510), new AbstractC15100b.b.i(new C5777N(C19463t0.f62527d, Boolean.TRUE), C2448C.m3857f(this, R.string.account_notifications, "getString(...)"), null, null, 28), new AbstractC15100b.b.C26191b(C2448C.m3857f(this, R.string.debug_sonos_ui, "getString(...)"), null, false, null, null, onSonosUiClicked, 510), new AbstractC15100b.b.C26191b(C2448C.m3857f(this, R.string.debug_consumptiononly_ui, "getString(...)"), null, false, null, null, onConsumptionUiClicked, 510)), null, 58);
    }

    public final void dismissSelectionDialog() {
        this._selectionDialog.setValue(null);
    }

    public final void dismissTextInputDialog() {
        this._textInputDialog.setValue(null);
    }

    public final List<AbstractC15100b> getPreferenceItems(InterfaceC21222a<Unit> onChromecastAppIdClicked, InterfaceC21233l<? super Boolean, Unit> onChromecastAllTypesToggled, InterfaceC21222a<Unit> onAudioFlavorListClicked, InterfaceC21233l<? super Boolean, Unit> onRandomAudioFlavorToggled, InterfaceC21233l<? super Boolean, Unit> onBitStreamSwitchingToggled, InterfaceC21233l<? super Boolean, Unit> onHlsAlwaysToggled, InterfaceC21233l<? super Boolean, Unit> onDefaultBandwidthMeterToggled, InterfaceC21233l<? super Boolean, Unit> onExperimentalAdaptiveTrackToggled, InterfaceC21222a<Unit> onKillMusicServiceClicked, InterfaceC21222a<Unit> onInternalFeaturesClicked, InterfaceC21222a<Unit> onDumpDbClicked, InterfaceC21233l<? super Boolean, Unit> onPafFileToggled, InterfaceC21222a<Unit> onCaptureLogsClicked, InterfaceC21233l<? super Boolean, Unit> onForceDataSaverToggled, InterfaceC21222a<Unit> onCrashAppleMusicClicked, InterfaceC21233l<? super Boolean, Unit> onLibraryLoggerToggled, InterfaceC21233l<? super Boolean, Unit> onLibraryAuditToggled, InterfaceC21222a<Unit> onDeveloperTokenClicked, InterfaceC21222a<Unit> onPrestoAppIdClicked, InterfaceC21222a<Unit> onIdmsEnvClicked, InterfaceC21222a<Unit> onAmsHeartbeatClicked, InterfaceC21233l<? super Boolean, Unit> onCpuLoggingWhenBackgroundedToggled, InterfaceC21222a<Unit> onMockNearbyLocationClicked, InterfaceC21222a<Unit> onWhatsNewClicked, InterfaceC21222a<Unit> onInappBannerClicked, InterfaceC21222a<Unit> onSonosUiClicked, InterfaceC21222a<Unit> onConsumptionUiClicked, InterfaceC21222a<Unit> onJingleIpClicked, InterfaceC21233l<? super Boolean, Unit> onLeakCanaryToggled, InterfaceC21222a<Unit> onGuidClicked, InterfaceC21222a<Unit> onApnsEnvironmentClicked, MediaPlaybackPreferences.FlavorSelection flavorSelection, boolean isDumpDbInProgress, boolean bitStreamSwitchingEnabled, boolean hlsAlwaysEnabled, boolean useDefaultBandwidthMeter, boolean experimentalAdaptiveTrackEnabled, boolean pafFileEnabled, String guid, String applicationUid) {
        C19981l.m26525g(onChromecastAppIdClicked, "onChromecastAppIdClicked");
        C19981l.m26525g(onChromecastAllTypesToggled, "onChromecastAllTypesToggled");
        C19981l.m26525g(onAudioFlavorListClicked, "onAudioFlavorListClicked");
        C19981l.m26525g(onRandomAudioFlavorToggled, "onRandomAudioFlavorToggled");
        C19981l.m26525g(onBitStreamSwitchingToggled, "onBitStreamSwitchingToggled");
        C19981l.m26525g(onHlsAlwaysToggled, "onHlsAlwaysToggled");
        C19981l.m26525g(onDefaultBandwidthMeterToggled, "onDefaultBandwidthMeterToggled");
        C19981l.m26525g(onExperimentalAdaptiveTrackToggled, "onExperimentalAdaptiveTrackToggled");
        C19981l.m26525g(onKillMusicServiceClicked, "onKillMusicServiceClicked");
        C19981l.m26525g(onInternalFeaturesClicked, "onInternalFeaturesClicked");
        C19981l.m26525g(onDumpDbClicked, "onDumpDbClicked");
        C19981l.m26525g(onPafFileToggled, "onPafFileToggled");
        C19981l.m26525g(onCaptureLogsClicked, "onCaptureLogsClicked");
        C19981l.m26525g(onForceDataSaverToggled, "onForceDataSaverToggled");
        C19981l.m26525g(onCrashAppleMusicClicked, "onCrashAppleMusicClicked");
        C19981l.m26525g(onLibraryLoggerToggled, "onLibraryLoggerToggled");
        C19981l.m26525g(onLibraryAuditToggled, "onLibraryAuditToggled");
        C19981l.m26525g(onDeveloperTokenClicked, "onDeveloperTokenClicked");
        C19981l.m26525g(onPrestoAppIdClicked, "onPrestoAppIdClicked");
        C19981l.m26525g(onIdmsEnvClicked, "onIdmsEnvClicked");
        C19981l.m26525g(onAmsHeartbeatClicked, "onAmsHeartbeatClicked");
        C19981l.m26525g(onCpuLoggingWhenBackgroundedToggled, "onCpuLoggingWhenBackgroundedToggled");
        C19981l.m26525g(onMockNearbyLocationClicked, "onMockNearbyLocationClicked");
        C19981l.m26525g(onWhatsNewClicked, "onWhatsNewClicked");
        C19981l.m26525g(onInappBannerClicked, "onInappBannerClicked");
        C19981l.m26525g(onSonosUiClicked, "onSonosUiClicked");
        C19981l.m26525g(onConsumptionUiClicked, "onConsumptionUiClicked");
        C19981l.m26525g(onJingleIpClicked, "onJingleIpClicked");
        C19981l.m26525g(onLeakCanaryToggled, "onLeakCanaryToggled");
        C19981l.m26525g(onGuidClicked, "onGuidClicked");
        C19981l.m26525g(onApnsEnvironmentClicked, "onApnsEnvironmentClicked");
        C19981l.m26525g(flavorSelection, "flavorSelection");
        C19981l.m26525g(guid, "guid");
        C19981l.m26525g(applicationUid, "applicationUid");
        ArrayList arrayList = new ArrayList();
        arrayList.add(getChromecastCategory(onChromecastAppIdClicked, onChromecastAllTypesToggled));
        arrayList.add(getPlaybackCategory(flavorSelection, bitStreamSwitchingEnabled, hlsAlwaysEnabled, useDefaultBandwidthMeter, experimentalAdaptiveTrackEnabled, onRandomAudioFlavorToggled, onAudioFlavorListClicked, onBitStreamSwitchingToggled, onHlsAlwaysToggled, onDefaultBandwidthMeterToggled, onExperimentalAdaptiveTrackToggled, onKillMusicServiceClicked));
        arrayList.add(getForceValuesCategory(pafFileEnabled, isDumpDbInProgress, onInternalFeaturesClicked, onDumpDbClicked, onPafFileToggled, onCaptureLogsClicked, onForceDataSaverToggled, onCrashAppleMusicClicked, onLibraryLoggerToggled, onLibraryAuditToggled, onDeveloperTokenClicked, onPrestoAppIdClicked, onIdmsEnvClicked, onAmsHeartbeatClicked, onCpuLoggingWhenBackgroundedToggled, onMockNearbyLocationClicked));
        arrayList.add(getShortcutsCategory(onWhatsNewClicked, onInappBannerClicked, onSonosUiClicked, onConsumptionUiClicked));
        arrayList.add(getApnsCategory(onApnsEnvironmentClicked));
        arrayList.add(getMiscellaneousCategory(guid, applicationUid, onJingleIpClicked, onLeakCanaryToggled, onGuidClicked));
        return arrayList;
    }

    public final InterfaceC4899x0<AbstractC4310e> getPreferencesStateFlow() {
        return this.preferencesStateFlow;
    }

    public final InterfaceC4899x0<C5819x> getSelectionDialog() {
        return this.selectionDialog;
    }

    public final C19374E0 getSettingsManager() {
        return this.settingsManager;
    }

    public final InterfaceC4899x0<C5772I> getTextInputDialog() {
        return this.textInputDialog;
    }

    public final void showSelectionDialog(EnumC5818w selection, String selected) {
        C19981l.m26525g(selection, "selection");
        C19981l.m26525g(selected, "selected");
        this._selectionDialog.setValue(new C5819x(selection, selected));
    }

    public final void showTextInputDialog(EnumC5771H textInput, String initialValue) {
        C19981l.m26525g(textInput, "textInput");
        C19981l.m26525g(initialValue, "initialValue");
        this._textInputDialog.setValue(new C5772I(textInput, initialValue));
    }
}
